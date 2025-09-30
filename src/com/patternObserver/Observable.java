package com.patternObserver;

public interface Observable {

    public void addObserver(ChangeObserver observer);

    public void removeObserver(ChangeObserver observer);

    public void clearObservers();

    public void notifyObservers(String operation, String changedData);
}
