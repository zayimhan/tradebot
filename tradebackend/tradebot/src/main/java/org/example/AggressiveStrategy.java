package org.example;

public class AggressiveStrategy implements TradingStrategy {
    @Override
    public boolean shouldEnter(TradeSignal signal) {
        System.out.println("--- [Strateji: AGRESIF] İnceleniyor ---");
        // Güven %50 olsa bile işlemi açar
        return signal.prediction == 1 && signal.confidence > 0.50;
    }
}