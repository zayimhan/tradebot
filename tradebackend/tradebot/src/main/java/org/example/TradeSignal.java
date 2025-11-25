package org.example;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// AŞAĞIDAKİ SATIR EKSİKTİ, BUNU EKLEMEK ZORUNDAYIZ:
@JsonIgnoreProperties(ignoreUnknown = true)
public class TradeSignal {

    public String symbol;
    public int prediction;
    public double confidence;
    public double current_price;

    @Override
    public String toString() {
        return "Sinyal { " + symbol + " | Tahmin: " + prediction + " | Güven: " + confidence + " | Fiyat: " + current_price + " }";
    }
}