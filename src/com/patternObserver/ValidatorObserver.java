package com.patternObserver;

public class ValidatorObserver implements ChangeObserver {
    @Override
    public void onChange(ImplStringBuilder source, String operation, String changedData) {

        // Пример валидации - запрещаем добавление определенных слов
        if (operation.equals("append") && changedData.contains("ерунда")) {
            System.out.println("{ПРОВЕРКА !} Обнаружено запрещенное слово!");
        }

        // Проверяем длину строки
        if (source.length() > 30) {
            System.out.println("{ПРОВЕРКА !} Внимание: строка превышает 30 символов!");
        }
    }
}
