package com.patternObserver;

public class Main {

    public static void main(String[] args) {
        //Создаем наблюдаемый StringBuilder
        ImplStringBuilder impStringBuilder = new ImplStringBuilder();

        // Создаем и регистрируем наблюдателей
        ChangeObserver logger = new LogObserver();
        ChangeObserver validator = new ValidatorObserver();

        impStringBuilder.addObserver(logger);
        impStringBuilder.addObserver(validator);

        System.out.println("=== Демонстрация ImpLStringBuilder ===\n");

        // Выполняем различные операции
        System.out.println("1. Добавление строк:");
        impStringBuilder.append("Hello, ");
        impStringBuilder.append("World!");

        System.out.println("\n2. Добавление чисел:");
        impStringBuilder.append("    Numbers: ");
        for (int i = 1; i <= 3; i++) {
            impStringBuilder.append(i).append(" ");
        }

        System.out.println("\n3. Вставка текста:");
        impStringBuilder.insert(7, "Beautiful ");

        System.out.println("\n4. Замена текста:");
        impStringBuilder.replace(17, 26, "Amazing");

        System.out.println("\n5. Удаление текста:");
        impStringBuilder.delete(24, 31);

        System.out.println("\n6. Реверс строки:");
        impStringBuilder.reverse();

        System.out.println("\n7. проверка строки:");
        impStringBuilder.append("ерунда");

//        System.out.println("\n7. проверка строки:");
//        impStringBuilder.append("ерунда");

        System.out.println("\n=== Финальная строка ===");
        System.out.println("Результат: " + impStringBuilder.toString());
    }

}
