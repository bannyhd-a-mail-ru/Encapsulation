package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {

    private int basePrice;
    private int discountPercentage;

    // Конструктор
    public DiscountedProduct(String productName, int basePrice, int discountPercentage) {
        super(productName);
        this.basePrice = basePrice;
        this.discountPercentage = discountPercentage;
    }

    @Override
    public int getPrice() {
        // Рассчитываем сумму скидки
        int discountAmount = (basePrice * discountPercentage) / 100;
        // Возвращаем цен с учетом скидки
        return basePrice - discountAmount;
    }
    // Геттеры для базовой цены и скидки
    public int getBasePrice() {
        return basePrice;
    }

    public int getDiscountPercentage() {
        return discountPercentage;
    }
    @Override
    public String toString() {
        return getProductName() + ": " + getPrice() + " (" + getDiscountPercentage() + "%)";
    }
    @Override
    public boolean isSpecial() {
        return true; // Товар со скидкой является специальным
    }


}
