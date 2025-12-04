package org.skypro.skyshop.product;

import org.skypro.skyshop.search.Searchable;

public abstract class Product implements Searchable {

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

    // Реализация метода интерфейса Searchable
    @Override
    public String getSearchTerm() {
        return productName; // Возвращаем имя товара как термина поиска
    }

    @Override
    public String getContentType() {
        return "PRODUCT"; // Возвращаем тип PRODUCT
    }

    @Override
    public String getName() {
        return productName; // Метод для получения имени объекта
    }

    @Override
    public String toString() {
        return productName; // Переопределяем toString для возвращения названия товара
    }


}
