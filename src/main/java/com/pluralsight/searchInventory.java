package com.pluralsight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;

public class searchInventory {
    public static void main(String[] args) {

        HashMap<String, Double>employees = new HashMap<>();

        FileReader fReader = new FileReader("C:\Users\ariel\pluralsight\workbook-3\search-inventory-map\employees.csv");
        BufferedReader bReader = new BufferedReader(fReader);


        BufferedReader buffReader = new BufferedReader((new FileReader("C:\Users\ariel\pluralsight\workbook-3\search-inventory-map\inventory.csv")));

        buffReader.read("Tool number| Tool| Tool Price");



    }
}
