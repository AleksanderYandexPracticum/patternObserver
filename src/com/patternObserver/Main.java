package com.patternObserver;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    //Создаем наблюдаемый StringBuilder
    public static ImplStringBuilder impStringBuilder = new ImplStringBuilder();
    // Создаем и регистрируем наблюдателей
    public static ChangeObserver logger = new LogObserver();
    public static ChangeObserver validator = new ValidatorObserver();

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        impStringBuilder.addObserver(logger);
        impStringBuilder.addObserver(validator);

        System.out.println("=== Демонстрация ImpLStringBuilder ===\n");


        while (true) {
            System.out.println("Введите команду для  создания(модификации) строки: ");
            System.out.println("\"1\" - append");
            System.out.println("\"2\" - insert");
            System.out.println("\"3\" - replace");
            System.out.println("\"4\" - delete");
            System.out.println("\"5\" - reverse");
            System.out.println("Если хотите выйти введеите: \" exit \"");
            String str = scanner.nextLine();
            if (str.equals("exit")) {
                break;
            } else if (str.equals("1") || str.equals("2") || str.equals("3") || str.equals("4") || str.equals("5")) {
                go(str);
            } else {
                System.out.println("Введите правильное значение !!!!!");
            }
        }

        System.out.println("\n6. проверка строки:");
        impStringBuilder.append("ерунда");

        System.out.println("\n === Финальная строка ===");
        System.out.println("Результат: " + impStringBuilder.toString());
    }

    private static void go(String str) {
        String text;
        String index1;
        String index2;
        switch (str) {
            case "1":
                System.out.println("Введите текс для добавления, пустую строку вводить нельзя!");
                text = scanner.nextLine();
                if (checkText(text)) {
                    System.out.println("\n1. Добавление строк:");
                    impStringBuilder.append(text);
                }
                break;
            case "2":
                System.out.println("Вставка текста, введите значение с которого нужно вставить текст!");
                String offset = scanner.nextLine();
                if (checkOffset(offset)) {
                    System.out.println("Вставка текста, пустую строку вводить нельзя!");
                    text = scanner.nextLine();
                    if (checkText(text)) {
                        System.out.println("\n2. Вставка текста:");
                        impStringBuilder.insert(Integer.parseInt(offset), text);
                    }
                }
                break;
            case "3":
                System.out.println("Замена текста, введите \"index1\" - начало где нужно вставить текст! от 0 до " + impStringBuilder.length());
                index1 = scanner.nextLine();
                System.out.println("Замена текста, введите \"index2\" - конец где нужно вставить текст! от 0 до " + impStringBuilder.length());
                index2 = scanner.nextLine();
                if (checkIndexs(index1, index2)) {
                    System.out.println("Вставка текста, пустую строку вводить нельзя!");
                    text = scanner.nextLine();
                    if (checkText(text)) {
                        System.out.println("\n3. Вставка текста:");
                        impStringBuilder.replace(Integer.parseInt(index1), Integer.parseInt(index2), text);
                    }
                }
                break;
            case "4":
                System.out.println("Замена текста, введите \"index1\" - начало где нужно удалить текст! от 0 до " + impStringBuilder.length());
                index1 = scanner.nextLine();
                System.out.println("Замена текста, введите \"index2\" - конец где нужно удалить текст! от 0 до " + impStringBuilder.length());
                index2 = scanner.nextLine();
                if (checkIndexs(index1, index2)) {
                    System.out.println("\n4. Удаление текста:");
                    impStringBuilder.delete(Integer.parseInt(index1), Integer.parseInt(index2));
                }
                break;
            case "5":
                System.out.println("\n5. Реверс строки:");
                impStringBuilder.reverse();
                break;
        }

    }

    public static boolean checkText(String str) {
        try {
            if (str == null || str.isEmpty()) throw new IOException();
            return true;
        } catch (Exception e) {
            System.out.println("Неправильный ввод, поле не может быть пустым!");
            return false;
        }
    }

    public static boolean checkOffset(String offset) {
        int start;
        try {
            if (offset == null || offset.isEmpty()) throw new IOException("Неправильный ввод! введите число");
            start = Integer.parseInt(offset);
            if (start < 0 || start > impStringBuilder.length())
                throw new IOException("Неправильный диапозон вставки текста, повторите ввод");
            return true;
        } catch (NumberFormatException e) {
            System.out.println("Неправильный ввод! введите число");
            return false;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static boolean checkIndexs(String index1, String index2) {
        int start;
        int end;
        try {
            if (index1 == null || index1.isEmpty() || index2 == null || index2.isEmpty())
                throw new IOException("Неправильный ввод! введите число");
            start = Integer.parseInt(index1);
            end = Integer.parseInt(index2);
            if (start < 0 || start > impStringBuilder.length()) {
                throw new IOException("Неправильный диапозон вставки текста, начальный индекс не может быть меньше 0 " +
                        "или больше длины исходного текста, повторите ввод");
            } else if (end < 0 || end > impStringBuilder.length()) {
                throw new IOException("Неправильный диапозон вставки текста, конечный индекс не может быть меньше 0 " +
                        "или больше длины исходного текста, повторите ввод");
            } else if (start > end) {
                throw new IOException("Неправильный диапозон вставки текста, начальный индекс не может быть меньше " +
                        "конечного индекса, повторите ввод");
            }
            return true;
        } catch (NumberFormatException e) {
            System.out.println("Неправильный ввод! введите число");
            return false;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

}
