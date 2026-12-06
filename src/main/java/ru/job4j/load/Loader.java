package ru.job4j.load;

public class Loader {
    public static void main(String[] args) throws ClassNotFoundException {
        Class loader = String.class;
        System.out.println("Класс переменной loader: " + loader);
        System.out.println("Загрузчик класса переменной loader:  " + loader.getClassLoader());
    }
}
