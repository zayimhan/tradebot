package org.example;

public class ConservativeStrategy implements TradingStrategy {
    @Override
    public boolean shouldEnter(TradeSignal signal) {
        System.out.println("--- [Strateji: GARANTİCİ] İnceleniyor ---");
        // Sadece Tahmin 1 ise VE Güven %80'den fazlaysa al
        return signal.prediction == 1 && signal.confidence > 0.80;
    }
}