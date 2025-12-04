package org.skypro.skyshop.article;

import org.skypro.skyshop.search.Searchable;

public final class Article implements Searchable {
    private final String title;
    private final String text;

    // Конструктор, который принимает название статьи и текст
    public Article(String title, String text) {
        this.title = title;
        this.text = text;
    }

    // Геттер для получения названия статьи
    public String getTitle() {
        return title;
    }

    // Геттер для получения текста статьи
    public String getText() {
        return text;
    }

    // Метод toString для преобразования статьи в строку
    @Override
    public String toString() {
        return title + text;
    }
    // Реализация метода интерфейса Searchable для получения термина поиска
    @Override
    public String getSearchTerm() {
        return this.toString(); // Возвращаем строку из toString как термина поиска
    }

    // Реализация метода интерфейса Searchable для получения типа контента
    @Override
    public String getContentType() {
        return "ARTICLE"; // Возвращаем тип ARTICLE
    }

    // Реализация метода для получения названия статьи
    @Override
    public String getName() {
        return title; // Возвращаем название статьи
    }
}
