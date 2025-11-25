package org.example;

public interface TradingStrategy {
    boolean shouldEnter(TradeSignal signal);
}