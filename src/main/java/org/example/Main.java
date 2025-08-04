package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        Storage storage = new Storage();
        storage.generateWarehouse();
        //System.out.println(storage);
        storage.writeToFile();

        List <Package> readPackages = new ArrayList<>();

        readPackages = storage.readFromCsv();

        System.out.println(readPackages);
        System.out.println('\n');

        storage.printSummary(readPackages);
    }
}