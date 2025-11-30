package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {

    public static void main(String[] args) {

        Product apples = new Product("Яблоки", 70);
        Product tomatoes = new Product("Помидоры", 250);
        Product cucumbers = new Product("Огурцы", 150);
        Product bread = new Product("Хлеб", 60);
        Product milk = new Product("Молоко", 50);
        Product coffee = new Product("Кофе", 450);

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














    }
}
