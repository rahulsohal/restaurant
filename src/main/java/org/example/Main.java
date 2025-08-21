package org.example;

import org.example.datagenerator.OrderDataGenerator;
public class Main {
    public static void main(String[] args) {
        OrderDataGenerator generator = new OrderDataGenerator();
        generator.placeOrders();
    }



}