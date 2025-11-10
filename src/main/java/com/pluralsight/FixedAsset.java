package com.pluralsight;

public abstract class FixedAsset implements Valuable {
    private String name;
    private double marketValue;

    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    @Override
    public double getValue() {
        return marketValue;
    }

    // Getters

    public String getName() {
        return name;
    }

    public double getMarketValue() {
        return marketValue;
    }
}
