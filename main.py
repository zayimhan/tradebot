from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
import yfinance as yf
import pandas as pd
import numpy as np
from sklearn.ensemble import RandomForestClassifier
from datetime import datetime, timedelta

app = FastAPI()


# İstek formatı
class PredictionRequest(BaseModel):
    symbol: str = "BTC-USD"  # Varsayılan değer


# Yardımcı Fonksiyon: Teknik İndikatörleri Hesapla (Feature Engineering)
def add_technical_indicators(df):
    df = df.copy()

    # 1. RSI (Relative Strength Index) - Piyasanın aşırı alım/satım durumu
    delta = df['Close'].diff()
    gain = (delta.where(delta > 0, 0)).rolling(window=14).mean()
    loss = (-delta.where(delta < 0, 0)).rolling(window=14).mean()
    rs = gain / loss
    df['RSI'] = 100 - (100 / (1 + rs))

    # 2. SMA (Simple Moving Average) - 10 günlük ortalama
    df['SMA_10'] = df['Close'].rolling(window=10).mean()

    # 3. Momentum - Anlık fiyatın 5 gün önceki fiyata oranı
    df['Momentum'] = df['Close'] / df['Close'].shift(5)

    # NaN (Boş) verileri temizle (indikatör hesaplarken ilk satırlar boş kalır)
    df = df.dropna()
    return df


@app.post("/predict")
def predict_market(request: PredictionRequest):
    try:
        # 1. VERİ TOPLAMA (Son 6 aylık veri)
        # Borsa verisi çekiliyor...
        ticker = yf.Ticker(request.symbol)
        data = ticker.history(period="6mo", interval="1d")

        if data.empty:
            raise HTTPException(status_code=404, detail="Sembol bulunamadı veya veri yok.")

        # 2. VERİ HAZIRLAMA & FEATURE ENGINEERING
        data = add_technical_indicators(data)

        # Hedef (Target): Yarınki fiyat, bugünkünden yüksekse 1, değilse 0
        data['Target'] = (data['Close'].shift(-1) > data['Close']).astype(int)

        # Modeli eğitmek için kullanılacak özellikler (Features)
        features = ['Close', 'RSI', 'SMA_10', 'Momentum', 'Volume']

        X = data[features]
        y = data['Target']

        # Son satır (bugün) hedefi bilinmiyor (çünkü yarın daha olmadı), onu ayıralım
        # Eğitim seti: Son gün hariç tüm günler
        X_train = X.iloc[:-1]
        y_train = y.iloc[:-1]

        # Tahmin edilecek gün: Bugünün verileri (son satır)
        X_today = X.iloc[[-1]]

        # 3. MODEL EĞİTİMİ (Random Forest)
        # n_estimators=100 -> 100 farklı karar ağacı kurar
        # min_samples_split=10 -> Aşırı ezberlemeyi (overfitting) engeller
        model = RandomForestClassifier(n_estimators=100, min_samples_split=10, random_state=42)
        model.fit(X_train, y_train)

        # 4. TAHMİN
        prediction = model.predict(X_today)[0]  # 1 veya 0
        probability = model.predict_proba(X_today)[0][1]  # Yükselme ihtimali (Örn: 0.75)

        current_price = data['Close'].iloc[-1]

        return {
            "symbol": request.symbol,
            "prediction": int(prediction),  # 1: AL, 0: SAT/BEKLE
            "confidence": round(float(probability), 2),  # Güven skoru (0.0 - 1.0 arası)
            "current_price": round(current_price, 2),
            "indicators": {
                "rsi": round(data['RSI'].iloc[-1], 2),
                "sma_10": round(data['SMA_10'].iloc[-1], 2)
            },
            "model": "Random Forest Classifier",
            "message": "Model başarıyla çalıştı."
        }

    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


# Test için root endpoint
@app.get("/")
def read_root():
    return {"status": "AI Service is Running"}