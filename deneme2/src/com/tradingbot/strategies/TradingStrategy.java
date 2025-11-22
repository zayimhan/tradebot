package com.tradingbot.strategies;

import com.tradingbot.core.PortfolioManager; // Cüzdan (Singleton) erişimi
import com.tradingbot.model.Candlestick;    // Veri Modeli

public abstract class TradingStrategy {

    // TEMPLATE METHOD (Değiştirilemez Akış)
    public final void executeTrade(Candlestick candle) {
        double currentPrice = candle.getClose();

        // 1. İndikatörleri hesapla
        calculateIndicators(candle);

        // 2. Cüzdan örneğini çağır (Singleton)
        PortfolioManager wallet = PortfolioManager.getInstance();

        // 3. Karar Mekanizması
        if (shouldBuy(candle)) {
            // Mantık: Bakiyenin %10'u ile alım yap
            double usdBalance = wallet.getBalanceUSD();
            double amountToBuy = (usdBalance * 0.10) / currentPrice;

            // Çok küçük küsuratlarla işlem yapma (Dust protection)
            if (amountToBuy > 0.00001) {
                System.out.println("   -> Sinyal: AL (Fiyat: $" + currentPrice + ")");
                wallet.buy(currentPrice, amountToBuy);
            }
        }
        else if (shouldSell(candle)) {
            // Mantık: Elindeki tüm BTC'yi sat
            double btcAssets = wallet.getAssetBTC();

            if (btcAssets > 0.00001) {
                System.out.println("   -> Sinyal: SAT (Fiyat: $" + currentPrice + ")");
                wallet.sell(currentPrice, btcAssets);
            }
        }
        else {
            // İşlem yok, bekle
            // System.out.println("   -> Karar: BEKLE"); // Konsolu kirletmemek için kapalı tutabilirsin
        }
    }

    // Alt sınıfların uyması gereken yeni imzalar (Hepsi Candlestick alıyor)
    protected abstract void calculateIndicators(Candlestick candle);
    protected abstract boolean shouldBuy(Candlestick candle);
    protected abstract boolean shouldSell(Candlestick candle);
}