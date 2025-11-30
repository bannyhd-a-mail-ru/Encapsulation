package org.skypro.skyshop.basket;

import java.util.Arrays;
import org.skypro.skyshop.product.Product;


public class ProductBasket {

    private Product[] products; // Массив для хранения продуктов
    private int currentIndex;   // Индекс текущего продукта в корзине

    //Конструктор
    public ProductBasket() {
        products = new Product[5]; // Инициализация массива из пяти элементов
        currentIndex = 0;          // Начальный индекс
    }

    // Метод добавления продукта в корзину
    public void addProduct(Product product) {
        if (currentIndex < products.length) { // Проверка, есть ли место в корзине
            products[currentIndex] = product; // Сохранение продукта в массив
            currentIndex++; // Увеличение индекса
        } else {
            System.out.println("Невозможно добавить продукт. Корзина полна."); // Сообщение о недостатке места
        }

    }
    // Метод получения общей стоимости корзины
    public int getTotalPrice() {
        int total = 0; // Переменная для хранения общей стоимости
        for (int i = 0; i < currentIndex; i++) { // Проход по всем продуктам в корзине
            if (products[i] != null) {
                total += products[i].getPrice(); // Суммирование стоимости каждого продукта
            }
        }
        return total; // Возврат общей стоимости
    }

    // Метод, который печатает содержимое корзины
    public void printProductBasket() {
        if (currentIndex == 0) {
            System.out.println("В корзине пусто."); // Сообщение о пустой корзине
            return;
        }
        int specialProductsCount = 0; // Счетчик специальных товаров

        for (int i = 0; i < currentIndex; i++) {
            if (products[i] != null) {
                System.out.println(products[i]); // Печать строкового представления продукта

                if (products[i].isSpecial()) {
                    specialProductsCount++;
                }
            }
        }
        System.out.println("Итого: " + getTotalPrice()); // Печать общей стоимости корзины
        System.out.println("Специальных товаров: " + specialProductsCount); // Печать количества специальных товаров
    }

    // Метод, проверяющий продукт в корзине по имени
    public boolean containsProduct(String name) {
        for (int i = 0; i < currentIndex; i++) {
            if (products[i] != null && products[i].getProductName().equals(name)) {
                System.out.println("Продукт " + name + " в корзине.");
                return true; // Продукт найден
            }
        }
        System.out.println("Продукт " + name + " отсутствует в корзине.");
        return false; // Продукт отсутствует
    }

    // Метод очистки корзины
    public void clearBasket() {
        Arrays.fill(products, null); // Устанавливаем все элементы массива в null
        currentIndex = 0; // Сбрасываем индекс
        System.out.println("Корзина очищена."); // Сообщение об очистке корзины
    }



}




