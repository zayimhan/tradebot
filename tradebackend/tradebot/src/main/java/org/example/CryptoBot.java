package org.example;
// Importlar aynı kalacak...
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CryptoBot extends TradingEngine {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    // YENİ: Botun bir stratejisi olmalı
    private TradingStrategy strategy;

    // Constructor'da stratejiyi istiyoruz
    public CryptoBot(TradingStrategy strategy) {
        this.strategy = strategy;
    }

    // Çalışırken strateji değiştirme imkanı (Strategy Pattern'in gücü)
    public void setStrategy(TradingStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    protected TradeSignal fetchSignal(String symbol) {
        // BURASI AYNI (HTTP İsteği kodu kalsın)
        try {
            String requestBody = "{\"symbol\": \"" + symbol + "\"}";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://127.0.0.1:8000/predict"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            System.out.println("[Internet] Python servisine bağlanılıyor...");
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return objectMapper.readValue(response.body(), TradeSignal.class);
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    protected boolean makeDecision(TradeSignal signal) {
        if (signal == null) return false;

        // ESKİ KODU SİL, YERİNE BUNU YAZ:
        // Kararı "Strateji" nesnesine bırakıyoruz
        return strategy.shouldEnter(signal);
    }

    @Override
    protected void executeOrder(String symbol, double price, String type) {
        System.out.println("[3] BORSAYA EMİR GÖNDERİLDİ: " + type + " " + symbol + " @ " + price + "$");
    }
}