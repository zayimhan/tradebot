package com.tradingbot.strategies;

import com.tradingbot.model.Candlestick;

public class MovingAverageStrategy extends TradingStrategy {

    @Override
    protected void calculateIndicators(Candlestick candle) {
        System.out.println("   [MA] Hareketli ortalama hesaplanıyor... (Kapanış: " + candle.getClose() + ")");
    }

    @Override
    protected boolean shouldBuy(Candlestick candle) {
        // Simülasyon: Fiyat tam 51.000 ise AL
        return candle.getClose() == 51000;
    }

    @Override
    protected boolean shouldSell(Candlestick candle) {
        // Simülasyon: Fiyat 53.000 üzeriyse SAT
        return candle.getClose() > 53000;
    }
}