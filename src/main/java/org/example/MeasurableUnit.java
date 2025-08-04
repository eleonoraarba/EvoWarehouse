package org.example;

public class MeasurableUnit {
    private String unit;
    private double value;

    public MeasurableUnit(String unit, double value) {
        this.unit = unit;
        this.value = value;
    }

    public MeasurableUnit() {
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "MeasurableUnit{" +
                "unit='" + unit + '\'' +
                ", value=" + value +
                '}';
    }
}
