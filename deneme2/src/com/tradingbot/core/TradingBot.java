package com.tradingbot.core;

import com.tradingbot.market.MarketObserver;
import com.tradingbot.model.Candlestick;
import com.tradingbot.strategies.TradingStrategy;

public class TradingBot implements MarketObserver {
    private String botName;
    private TradingStrategy strategy;

    public TradingBot(String botName, TradingStrategy initialStrategy) {
        this.botName = botName;
        this.strategy = initialStrategy;
    }

    public void setStrategy(TradingStrategy strategy) {
        this.strategy = strategy;
        System.out.println(">>> " + botName + " stratejisini değiştirdi: " + strategy.getClass().getSimpleName());
    }

    // DEĞİŞİKLİK: Observer metodunun yeni imzasına uyduk
    @Override
    public void update(String symbol, Candlestick candle) {
        System.out.println(botName + " veriyi aldı: $" + candle.getClose());

        // Stratejiye mum verisini iletiyoruz
        strategy.executeTrade(candle);
    }
}