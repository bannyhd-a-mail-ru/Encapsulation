package org.skypro.skyshop.product;

public class FixPriceProduct extends Product {

    // Приватная константа фиксированной цены
    private static final int FIXED_PRICE=200;

    // Конструктор
    public FixPriceProduct(String productName) {
        super(productName);
    }
    @Override
    public int getPrice() {
        return FIXED_PRICE; // Возвращаем фиксированную цену
    }
    @Override
    public String toString() {
        return getProductName() + ": Фиксированная цена " + FIXED_PRICE;
    }

    @Override
    public boolean isSpecial() {
        return true; // Товар с фиксированной ценой является специальным
    }

}
