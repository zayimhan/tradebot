package com.tradingbot.market;

import com.tradingbot.model.Candlestick;
import java.util.ArrayList;
import java.util.List;

public class MarketData {
    private List<MarketObserver> observers = new ArrayList<>();

    // DEĞİŞİKLİK: Artık sadece fiyat değil, tüm mum verisini tutuyoruz
    private Candlestick currentCandle;
    private String symbol;

    public MarketData(String symbol) {
        this.symbol = symbol;
    }

    public void addObserver(MarketObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(MarketObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (MarketObserver observer : observers) {
            // DEĞİŞİKLİK: Observer'lara mum nesnesini gönderiyoruz
            observer.update(symbol, currentCandle);
        }
    }

    // DEĞİŞİKLİK: setPrice yerine setCandle geldi
    public void setCandle(Candlestick newCandle) {
        this.currentCandle = newCandle;
        System.out.println("\n--- PİYASA GÜNCELLEMESİ: " + symbol + " " + newCandle.toString() + " ---");
        notifyObservers();
    }
}