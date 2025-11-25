package org.example;

public class Main {
    public static void main(String[] args) {
        // 1. Botu önce "GARANTİCİ" modda başlat
        System.out.println("MOD 1: Garantici Bot Başlatılıyor...");
        TradingEngine bot = new CryptoBot(new ConservativeStrategy());
        bot.runTradeCycle("BTC-USD");

        System.out.println("\n--------------------------------------\n");

        // 2. Aynı botu "AGRESİF" moda al (Runtime'da strateji değişimi)
        System.out.println("MOD 2: Bot Agresif Moda Alınıyor...");
        ((CryptoBot) bot).setStrategy(new AggressiveStrategy()); // Cast işlemi
        bot.runTradeCycle("ETH-USD");
    }
}