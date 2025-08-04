package org.example;

public abstract class  Product {
    private String name;
    private String nutritionalQuality;
    private double pricePerUnit;
    private MeasurableUnit measurableUnit;


    public Product(String name, String nutritionalQuality, double pricePerUnit, MeasurableUnit measurableUnit) {
        this.name = name;
        this.nutritionalQuality = nutritionalQuality;
        this.pricePerUnit = pricePerUnit;
        this.measurableUnit = measurableUnit;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(int pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNutritionalQuality() {
        return nutritionalQuality;
    }

    public void setNutritionalQuality(String nutritionalQuality) {
        this.nutritionalQuality = nutritionalQuality;
    }

    public void setPricePerUnit(double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    public MeasurableUnit getMeasurableUnit() {
        return measurableUnit;
    }

    public void setMeasurableUnit(MeasurableUnit measurableUnit) {
        this.measurableUnit = measurableUnit;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", nutritionalQuality='" + nutritionalQuality + '\'' +
                ", pricePerUnit=" + pricePerUnit +
                ", measurableUnit=" + measurableUnit +
                '}';
    }
}
