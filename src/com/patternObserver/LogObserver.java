package com.patternObserver;

public class LogObserver implements ChangeObserver {

    @Override
    public void onChange(ImplStringBuilder source, String operation, String changedData) {
        System.out.printf("[LOG] Операция: %-30s Изменение: %-30s Текущая строка: '%s'%n",
                operation, changedData, source.toString());
    }

}
