package org.example;

public class Vegetable extends Product{
    private String producer;

    public Vegetable(String name, String nutritionalQuality, double pricePerUnit, MeasurableUnit measurableUnit, String producer) {
        super(name, nutritionalQuality, pricePerUnit, measurableUnit);
        this.producer = producer;
    }

    public String getProducer() {
        return producer;
    }

    public void setProducer(String producer) {
        this.producer = producer;
    }
}
