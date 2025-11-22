package com.tradingbot;

import com.tradingbot.core.PortfolioManager;
import com.tradingbot.core.TradingBot;
import com.tradingbot.market.MarketData;
import com.tradingbot.model.Candlestick;
import com.tradingbot.strategies.MovingAverageStrategy;
import com.tradingbot.strategies.RSIStrategy;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== AI TRADING BOT V2.0 SİMÜLASYONU BAŞLIYOR ===");

        // Singleton Cüzdanı çağır ve başlangıç bakiyesini göster
        PortfolioManager wallet = PortfolioManager.getInstance();
        System.out.println(">>> BAŞLANGIÇ BAKİYESİ: $" + wallet.getBalanceUSD() + " | BTC: " + wallet.getAssetBTC() + "\n");

        // 1. Piyasa (Subject) Oluştur
        MarketData market = new MarketData("BTC/USD");

        // 2. Botları Oluştur (Bot 1 ve 2 aynı cüzdanı kullanır - Singleton Farkı)
        TradingBot bot1 = new TradingBot("Bot-1 (Agresif)", new RSIStrategy());
        TradingBot bot2 = new TradingBot("Bot-2 (Garantici)", new MovingAverageStrategy());

        // 3. Botları Piyasaya Abone Et
        market.addObserver(bot1);
        market.addObserver(bot2);

        // 4. GELİŞMİŞ SİMÜLASYON VERİLERİ (Mum Çubukları)
        // Format: Open, High, Low, Close, Timestamp
        Candlestick[] history = {
                new Candlestick(49000, 49600, 48900, 49500, 1620001000), // Senaryo 1: Düşük fiyat (Bot-1 ALMALI)
                new Candlestick(49500, 50600, 49400, 50500, 1620002000), // Fiyat artıyor
                new Candlestick(50500, 51200, 50400, 51000, 1620003000), // Senaryo 2: Bot-2 ALMALI (Fiyat: 51000)
                new Candlestick(51000, 54600, 50900, 54500, 1620004000), // Senaryo 3: Çok yükseldi (İKİSİ DE SATMALI)
                new Candlestick(54500, 54600, 47900, 48000, 1620005000)  // Fiyat çakıldı
        };

        // 5. Döngüyü Başlat
        for (Candlestick candle : history) {
            market.setCandle(candle); // Tüm botlar tetiklenir ve işlem yapar

            // Dinamik Strateji Değişimi Örneği
            if (candle.getClose() == 51000) {
                System.out.println("\n!!! KRİTİK PİYASA DEĞİŞİMİ - Bot-1 Strateji Değiştiriyor !!!");
                bot1.setStrategy(new MovingAverageStrategy());
            }

            Thread.sleep(1500); // Okumak için bekle
        }

        System.out.println("\n=== SİMÜLASYON SONU ===");
        System.out.println(">>> FİNAL BAKİYESİ: $" + wallet.getBalanceUSD() + " | BTC: " + wallet.getAssetBTC());
    }
}