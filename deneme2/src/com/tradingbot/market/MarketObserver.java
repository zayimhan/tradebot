package com.tradingbot.market;
import com.tradingbot.model.Candlestick;

public interface MarketObserver {
    void update(String symbol, Candlestick candle); // Parametre değişti
}