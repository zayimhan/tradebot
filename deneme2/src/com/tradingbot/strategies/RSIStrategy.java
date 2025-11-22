package com.tradingbot.strategies;

import com.tradingbot.model.Candlestick;

public class RSIStrategy extends TradingStrategy {

    @Override
    protected void calculateIndicators(Candlestick candle) {
        // Gerçek projede burada 14 günlük RSI formülü olur.
        // Simülasyon için sadece log basıyoruz.
        System.out.println("   [RSI] Momentum analizi yapılıyor... (Kapanış: " + candle.getClose() + ")");
    }

    @Override
    protected boolean shouldBuy(Candlestick candle) {
        // Simülasyon: Fiyat 50.000 altındaysa AL
        return candle.getClose() < 50000;
    }

    @Override
    protected boolean shouldSell(Candlestick candle) {
        // Simülasyon: Fiyat 54.000 üstündeyse SAT
        return candle.getClose() > 54000;
    }
}