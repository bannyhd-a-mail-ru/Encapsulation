package org.skypro.skyshop.search;

public interface Searchable {

    // Метод получения термина поиска
    String getSearchTerm();

    // Метод получения типа контента
    String getContentType();

    // Метод получения имени объекта
    String getName();

    // Метод для преобразования Searchable объекта в строку
    default String getStringRepresentation() {
        return getName() + " — тип: " + getContentType();
    }
}
