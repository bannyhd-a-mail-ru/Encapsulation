package org.skypro.skyshop.search;

public class SearchEngine {

    private Searchable[] items; // Массив для хранения объектов Searchable
    private int currentIndex; // Текущий индекс для добавления элементов

    // Конструктор, принимающий размер массива
    public SearchEngine(int size) {
        items = new Searchable[size];
        currentIndex = 0;
    }

    // Метод для добавления нового объекта Searchable в массив
    public void add(Searchable item) {
        if (currentIndex < items.length) { // Проверяем, есть ли место в массиве
            items[currentIndex] = item;
            currentIndex++;
        } else {
            System.out.println("Массив полон, не удалось добавить элемент: " + item);
        }
    }

    // Метод для поиска совпадений по введенной строке
    public Searchable[] search(String searchTerm) {
        Searchable[] results = new Searchable[5]; // Массив для хранения результатов
        int resultCount = 0;

        for (Searchable item : items) {
            if (item != null && item.getSearchTerm().toLowerCase().contains(searchTerm.toLowerCase())) {
                if (resultCount < 5) { // Проверяем количество результатов
                    results[resultCount] = item;
                    resultCount++;
                } else {
                    break; // Прерываем цикл, если найдено 5 совпадений
                }
            }
        }

        return results; // Возвращаем массив из 5 результатов
    }
}
