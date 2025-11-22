package com.tradingbot.core;

public class PortfolioManager {
    // 1. Singleton Instance
    private static PortfolioManager instance;

    // Bakiye (USD) ve Varlık (BTC)
    private double balanceUSD;
    private double assetBTC;

    // Constructor private yapılır (Dışarıdan new'lenemez)
    private PortfolioManager() {
        this.balanceUSD = 10000.0; // Başlangıç: 10.000 Dolar
        this.assetBTC = 0.0;
    }

    // Global erişim noktası
    public static PortfolioManager getInstance() {
        if (instance == null) {
            instance = new PortfolioManager();
        }
        return instance;
    }

    public void buy(double price, double amountBTC) {
        double cost = price * amountBTC;
        if (balanceUSD >= cost) {
            balanceUSD -= cost;
            assetBTC += amountBTC;
            System.out.println("   [CÜZDAN] ALIM BAŞARILI! Kalan USD: " + balanceUSD + ", Toplam BTC: " + assetBTC);
        } else {
            System.out.println("   [HATA] Yetersiz Bakiye!");
        }
    }

    public void sell(double price, double amountBTC) {
        if (assetBTC >= amountBTC) {
            double income = price * amountBTC;
            assetBTC -= amountBTC;
            balanceUSD += income;
            System.out.println("   [CÜZDAN] SATIM BAŞARILI! Yeni USD: " + balanceUSD + ", Kalan BTC: " + assetBTC);
        } else {
            System.out.println("   [HATA] Satacak BTC yok!");
        }
    }

    public double getBalanceUSD() { return balanceUSD; }
    public double getAssetBTC() { return assetBTC; }
}