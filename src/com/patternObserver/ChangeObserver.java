package com.patternObserver;

public interface ChangeObserver {
    void onChange(ImplStringBuilder source, String operation, String changedData);
}

