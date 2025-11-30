package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.SimpleProduct;

public class App {

    public static void main(String[] args) {

        SimpleProduct apples = new SimpleProduct("Яблоки", 70);
        SimpleProduct tomatoes = new SimpleProduct("Помидоры", 250);
        SimpleProduct cucumbers = new SimpleProduct("Огурцы", 150);
        SimpleProduct bread = new SimpleProduct("Хлеб", 60);
        SimpleProduct milk = new SimpleProduct("Молоко", 50);
        SimpleProduct coffee = new SimpleProduct("Кофе", 450);

        // Создание корзины
        ProductBasket basket = new ProductBasket();

        // Добавление продукта в корзину
        basket.addProduct(apples);
        basket.addProduct(tomatoes);
        basket.addProduct(cucumbers);
        basket.addProduct(bread);
        basket.addProduct(milk);

        // Печать содержимого корзины с несколькими товарами и общей стоимости корзины
        basket.printProductBasket();

        // Получение стоимости корзины с несколькими товарами
        System.out.println("Общая стоимость корзины: " + basket.getTotalPrice());

        // Добавление продукта в заполненную корзину, в которой нет свободного места
        basket.addProduct(coffee);

        // Поиск товара, который есть в корзине
        basket.containsProduct("Яблоки");

        // Поиск товара, которого нет в корзине
        basket.containsProduct("Кофе");

        // Очистка корзины
        basket.clearBasket();

        // Печать содержимого пустой корзины
        basket.printProductBasket();

        // Получение стоимости пустой корзины
        System.out.println("Общая стоимость корзины: " + basket.getTotalPrice());

        // Поиск товара по имени в пустой корзине
        basket.containsProduct("Яблоки");

        FixPriceProduct iceCream = new FixPriceProduct("Мороженное");
        DiscountedProduct mandarins = new DiscountedProduct("Мандарины",250,20);

        // Добавление продукта в корзину
        basket.addProduct(apples);
        basket.addProduct(tomatoes);
        basket.addProduct(cucumbers);
        basket.addProduct(iceCream);
        basket.addProduct(mandarins);

        // Печать содержимого корзины с несколькими товарами и общей стоимости корзины
        basket.printProductBasket();



    }
}
