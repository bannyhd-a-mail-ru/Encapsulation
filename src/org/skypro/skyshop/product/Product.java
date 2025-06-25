package org.skypro.skyshop.product;

public class Product {

    private String productName;
    private int price;

    //Конструктор
    public Product(String productName, int price) {
        this.productName = productName;
        this.price = price;
    }
    //Геттеры
    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }
}
