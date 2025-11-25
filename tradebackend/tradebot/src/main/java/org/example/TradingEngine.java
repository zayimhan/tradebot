package org.example;

public abstract class TradingEngine {

    // TEMPLATE METHOD: Bu metod 'final'dır, yani akış değiştirilemez.
    public final void runTradeCycle(String symbol) {
        System.out.println("\n========== " + symbol + " ANALİZİ BAŞLATILIYOR ==========");

        // ADIM 1: Veriyi Getir (Python'dan)
        TradeSignal signal = fetchSignal(symbol);
        System.out.println("[1] AI Analizi Geldi: " + signal);

        // ADIM 2: Stratejik Karar Ver
        boolean shouldTrade = makeDecision(signal);

        // ADIM 3: Kararı Uygula (veya Uygulama)
        if (shouldTrade) {
            executeOrder(symbol, signal.current_price, "ALIM");
        } else {
            System.out.println("[3] Sonuç: İşlem Yapılmadı (Riskli veya Sinyal Zayıf)");
        }
        System.out.println("========================================================\n");
    }

    // Alt sınıflar bu metodların içini doldurmak zorundadır (Abstract)
    protected abstract TradeSignal fetchSignal(String symbol);
    protected abstract boolean makeDecision(TradeSignal signal);
    protected abstract void executeOrder(String symbol, double price, String type);
}
