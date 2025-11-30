package org.skypro.skyshop.product;

public abstract class Product {

    private String productName;


    //Конструктор
    public Product(String productName) {
        this.productName = productName;

    }
    //Геттеры
    public String getProductName() {
        return productName;
    }

    // Абстрактный метод для получения цены
    public abstract int getPrice();

    public boolean isSpecial() {
        return false; // По умолчанию, обычный товар не специальный
    }


}
