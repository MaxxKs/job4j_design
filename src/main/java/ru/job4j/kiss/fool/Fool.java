package ru.job4j.kiss.fool;

import java.util.Scanner;

public class Fool {

    public static void main(String[] args) {
        System.out.println("Игра FizzBuzz.");
        var input = new Scanner(System.in);
        var startAt = 1;
        while (startAt < 100) {
            System.out.println(check(startAt));
            startAt++;
            var answer = input.nextLine();
            if (!check(startAt).equals(answer)) {
                System.out.println("Ошибка. Начинай снова.");
                startAt = 0;
            }
            startAt++;
        }
    }

    public static String check(int startAt) {
        if (startAt % 3 == 0 && startAt % 5 == 0) {
            return "FizzBuzz";
        }
        if (startAt % 3 == 0) {
            return "Fizz";
        }
        if (startAt % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(startAt);
    }
}