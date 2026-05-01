package com.icalonics.collection_framework.entity;

public class Product {
    int id;
    String name;
    String brand;
    double price;

    public Product(int id, String name, String brand, double price) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
    }
    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', brand='" + brand + "', price=" + price + "}";
    }
}