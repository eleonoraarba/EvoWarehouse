package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Package {
    private Product product;
    private LocalDate entryDate;
    private LocalDate expirationDate;
    private LocalDate lastDiscountDate;
    private int quantityOfProduct;

    public Package(Product product, LocalDate entryDate, LocalDate expirationDate, LocalDate lastDiscountDate, int quantityOfProduct) {
        this.product = product;
        this.entryDate = entryDate;
        this.expirationDate = expirationDate;
        this.lastDiscountDate = lastDiscountDate;
        this.quantityOfProduct = quantityOfProduct;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }


    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public LocalDate getLastDiscountDate() {
        return lastDiscountDate;
    }

    public void setLastDiscountDate(LocalDate lastDiscountDate) {
        this.lastDiscountDate = lastDiscountDate;
    }

    public int getQuantityOfProduct() {
        return quantityOfProduct;
    }

    public void setQuantityOfProduct(int quantityOfProduct) {
        this.quantityOfProduct = quantityOfProduct;
    }

    public Package() {
    }

    @Override
    public String toString() {
        return "Package{" +
                "product=" + product +
                ", entryDate=" + entryDate +
                ", expirationDate=" + expirationDate +
                ", lastDiscountDate=" + lastDiscountDate +
                ", quantityOfProduct=" + quantityOfProduct +
                '}';
    }
}
