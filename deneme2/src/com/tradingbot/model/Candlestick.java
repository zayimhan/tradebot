package com.tradingbot.model;

public class Candlestick {
    private double open;
    private double close;
    private double high;
    private double low;
    private long timestamp;

    public Candlestick(double open, double high, double low, double close, long timestamp) {
        this.open = open;
        this.high = high;
        this.low = low;
        this.close = close;
        this.timestamp = timestamp;
    }

    public double getClose() { return close; }
    // Diğer getterlar eklenebilir...

    @Override
    public String toString() {
        return String.format("[Zaman: %d | Kapanış: $%.2f]", timestamp, close);
    }
}