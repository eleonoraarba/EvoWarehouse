package org.example;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Storage {

    private List<Package> packages = new ArrayList<>();


    public static LocalDate getRandomDateBetween(LocalDate start, LocalDate end) {
        long days = ChronoUnit.DAYS.between(start, end);
        long randomDays = ThreadLocalRandom.current().nextLong(days + 1);
        return start.plusDays(randomDays);
    }
    public void generateWarehouse(){

        List<Product> products = new ArrayList<>();
        List<MeasurableUnit> measurableUnits = new ArrayList<>();

        MeasurableUnit m1 = new MeasurableUnit();
        m1.setUnit("Kg");
        Random r = new Random();
        int kgValue = r.nextInt(250-50) + 50;
        m1.setValue(kgValue);

        MeasurableUnit m2 = new MeasurableUnit();
        m2.setUnit("Bag ");
        m2.setValue(10);

        MeasurableUnit m3 = new MeasurableUnit();
        m3.setUnit("Bag");
        m3.setValue(4);

        MeasurableUnit m4 = new MeasurableUnit();
        m4.setUnit("Box");
        m4.setValue(6);

        MeasurableUnit m5 = new MeasurableUnit();
        m5.setUnit("Bag");
        m5.setValue(2.5);

        MeasurableUnit m6 = new MeasurableUnit();
        m6.setUnit("Pack");
        int packValue = r.nextInt(500 - 100) + 100;
        m6.setValue(packValue);


        Fruit p1 = new Fruit("Apples", "Bio", 6, m1);
        Vegetable p2 = new Vegetable("Potatoes", "Bio", 15, m2,"Farm");
        Vegetable p3 = new Vegetable("Onions", "Bio", 2.5, m3,"Farm");
        Fruit p4 = new Fruit("Peaches", "Not bio", 30, m4);
        Fruit p5 = new Fruit("Oranges", "Bio", 13, m5);
        OtherTypeOfProduct p6 = new OtherTypeOfProduct("Crackers", "Not bio", 2, m6);

        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);
        products.add(p5);
        products.add(p6);

        for (int i = 0; i < 100; i++){

            Package newPackage = new Package();
            int random = r.nextInt(6);
            newPackage.setProduct(products.get(random));

            int randomQuantity = r.nextInt(29) + 1; // minim 1
            newPackage.setQuantityOfProduct(randomQuantity);

            LocalDate startDateForFirst = LocalDate.of(2024, 1, 1);
            LocalDate endDateForFirst = LocalDate.now();
            LocalDate startDate = getRandomDateBetween(startDateForFirst, endDateForFirst);

            LocalDate endDateSecond = startDate.plusMonths(6);

            LocalDate endDate = getRandomDateBetween(startDate, endDateSecond);

            newPackage.setEntryDate(startDate);
            newPackage.setExpirationDate(endDate);

            packages.add(newPackage);

        }
    }

    public void writeToFile() {
            try (CSVWriter writer = new CSVWriter(new FileWriter("warehouse.csv"))) {

                String[] header = {"ENTRYDATE", "EXPIRATIONDATE", "LASTDISCOUNTDATE", "QUANTITY","UNIT", "UNIT_VALUE", "PRODUCT_NAME", "NUTRITIONAL_QUALITY", "PRICE_PER_UNIT", "PRODUCER", "CATEGORY"};
                writer.writeNext(header);

                for (Package p : packages) {
                    String producer = " ";
                    String category;

                    if (p.getProduct() instanceof Vegetable) {
                        producer = ((Vegetable) p.getProduct()).getProducer();
                        category = "Vegetable";
                    }
                    else if(p.getProduct() instanceof Fruit){
                        category = "Fruit";
                    }
                    else {
                        category = "Other";
                    }

                    String[] line = {
                            String.valueOf(p.getEntryDate()),
                            String.valueOf(p.getExpirationDate()),
                            String.valueOf(p.getLastDiscountDate()),
                            String.valueOf(p.getQuantityOfProduct()),
                            p.getProduct().getMeasurableUnit().getUnit(),
                            String.valueOf(p.getProduct().getMeasurableUnit().getValue()),
                            p.getProduct().getName(),
                            p.getProduct().getNutritionalQuality(),
                            String.valueOf(p.getProduct().getPricePerUnit()),
                            producer,
                            category
                    };

                    writer.writeNext(line);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
    }

    public List<Package> readFromCsv(){

        List<Package> readPackages = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader("warehouse.csv"))) {
            String[] row;
            boolean isFirstLine = true;

            while ((row = reader.readNext()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String entryDateRead = row[0];
                String expirationDateRead = row[1];
                String lastDiscountDateRead = row[2];
                int quantity = Integer.parseInt(row[3]);
                String unit = row[4];
                double unitValue = Double.parseDouble(row[5]);
                String productName = row[6];
                String quality = row[7];
                double price = Double.parseDouble(row[8]);
                String producer = row[9].trim();
                String category = row[10].trim();

                MeasurableUnit MeasurableUnit = new MeasurableUnit(unit, unitValue);

                Product product;
                if (category.equalsIgnoreCase("Vegetable")) {
                    product = new Vegetable(productName, quality, price, MeasurableUnit, producer);
                } else if(category.equalsIgnoreCase("Fruit")) {
                    product = new Fruit(productName, quality, price, MeasurableUnit);
                }
                else{
                    product = new OtherTypeOfProduct(productName, quality, price, MeasurableUnit);
                }

                LocalDate entryDate = LocalDate.parse(entryDateRead);
                LocalDate expirationDate = LocalDate.parse(expirationDateRead);

                LocalDate lastDiscountDate = null;
                if (lastDiscountDateRead != null &&
                        !lastDiscountDateRead.isBlank() &&
                        !lastDiscountDateRead.equalsIgnoreCase("null")) {

                    lastDiscountDate = LocalDate.parse(lastDiscountDateRead);
                }

                Package newPackage = new Package(product, entryDate, expirationDate, lastDiscountDate, quantity);
                readPackages.add(newPackage);
            }
        } catch (CsvValidationException | IOException e) {
            throw new RuntimeException(e);
        }

        return readPackages;

    }

    public Storage() {
    }

    public List<Package> getPackages() {
        return packages;
    }

    public void setPackages(List<Package> packages) {
        this.packages = packages;
    }

    @Override
    public String toString() {
        return "Storage{" +
                "packages=" + packages +
                '}';
    }


    public void printSummary(List<Package> packages) {

        System.out.println("Warehouse:");
        List<Fruit> fruits = new ArrayList<>();
        List<Vegetable> vegetables = new ArrayList<>();
        List<OtherTypeOfProduct> otherTypeOfProducts = new ArrayList<>();

        double totalUnitValueFruits = 0;
        double totalPriceFruits = 0;

        double totalUnitValueVeg = 0;
        double totalPriceVeg = 0;

        double totalUnitValueOther = 0;
        double totalPriceOther = 0;

        packages.removeIf(p -> {
            return p.getExpirationDate().isBefore(LocalDate.now());
        });

        for (Package p : packages) {

            if (p.getProduct() instanceof Fruit) {
                int quantity = p.getQuantityOfProduct();
                totalPriceFruits += p.getProduct().getPricePerUnit() * p.getQuantityOfProduct();
                totalUnitValueFruits += p.getProduct().getMeasurableUnit().getValue() * quantity;

                fruits.add((Fruit) p.getProduct());
            }
            if (p.getProduct() instanceof Vegetable) {
                int quantity = p.getQuantityOfProduct();
                totalPriceVeg += p.getProduct().getPricePerUnit() * quantity;
                totalUnitValueVeg += p.getProduct().getMeasurableUnit().getValue() * quantity;

                vegetables.add((Vegetable) p.getProduct());
            } else if (p.getProduct() instanceof OtherTypeOfProduct) {
                int quantity = p.getQuantityOfProduct();
                totalPriceOther += p.getProduct().getPricePerUnit() * quantity;
                totalUnitValueOther += p.getProduct().getMeasurableUnit().getValue() * quantity;

                otherTypeOfProducts.add((OtherTypeOfProduct) p.getProduct());
            }
        }

        System.out.println("    Fruits: Total: " + totalUnitValueFruits + " kg Total Price: " + totalPriceFruits);
        System.out.println("    Vegetables: Total: " + totalUnitValueVeg + " kg Total Price: " + totalPriceVeg);
        System.out.println("    Other: Total: " + totalUnitValueOther + " kg Total Price: " + totalPriceOther);

        int fruitIndex = 1;
        int vegIndex = 1;
        int otherIndex = 1;
        for (Package p : packages) {

            int index = 0;
            String category = null;
            if (p.getProduct() instanceof Fruit) {
                category = "Fruit";
                index = fruitIndex++;
            } else if (p.getProduct() instanceof Vegetable) {
                category = "Vegetable";
                index = vegIndex++;
            } else {
                category = "Other";
                index = otherIndex++;
            }

            String name = p.getProduct().getName();
            int quantity = p.getQuantityOfProduct();
            String unit = p.getProduct().getMeasurableUnit().getUnit();
            double value = p.getProduct().getMeasurableUnit().getValue() * p.getProduct().getMeasurableUnit().getValue();
            double unitPrice = p.getProduct().getPricePerUnit();
            double totalPrice = unitPrice * quantity;

            double discountedPrice = Storage.priceDropping(p, LocalDate.now());
            double totalPriceDiscounted = discountedPrice * quantity;

            double discountPercent = 100 * (unitPrice - discountedPrice) / unitPrice;
            double discountAmount = (unitPrice - discountedPrice) * quantity;

            System.out.println("        " + category + " " + index + " " + name + ": " + quantity + " " + unit + "( " + value + " )" + " Unit price: " + discountedPrice +
                    " Total Price: " + totalPrice+  ", Discount: " +  discountPercent +
                    "% (" + discountAmount + ")" + "Price after discount: " + totalPriceDiscounted);

        }
    }

    public static double priceDropping(Package pack, LocalDate today) {
        Product product = pack.getProduct();
        LocalDate expiration = pack.getExpirationDate();
        double price = product.getPricePerUnit();

        long weeksUntilExpiration = ChronoUnit.WEEKS.between(today, expiration);

        if (product instanceof Fruit) {
            if (weeksUntilExpiration <= 5) {
                long discountWeeks = 5 - weeksUntilExpiration;
                double discount = discountWeeks * 0.10;
                discount = Math.min(discount, 0.5);
                return price * (1 - discount);
            }
        } else if (product instanceof Vegetable) {
            if (weeksUntilExpiration <= 4) {
                long discountWeeks = 4 - weeksUntilExpiration;
                double discount = discountWeeks * 0.05;
                discount = Math.min(discount, 0.25);
                return price * (1 - discount);
            }
        }

        return price;
    }
}
