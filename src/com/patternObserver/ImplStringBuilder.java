package com.patternObserver;

import java.util.ArrayList;
import java.util.List;

public class ImplStringBuilder implements Observable {
    private StringBuilder stringBuilder;
    private List<ChangeObserver> observers;

    public ImplStringBuilder() {
        this.stringBuilder = new StringBuilder();
        this.observers = new ArrayList<>();
    }

    // Основные методы,  StringBuilder
    public ImplStringBuilder append(String str) {
        stringBuilder.append(str);
        notifyObservers("append", str);
        return this;
    }

    public ImplStringBuilder append(Object obj) {
        String str = String.valueOf(obj);
        stringBuilder.append(str);
        notifyObservers("append", str);
        return this;
    }

    public ImplStringBuilder append(StringBuffer sb) {
        stringBuilder.append(sb);
        notifyObservers("append", sb.toString());
        return this;
    }

    public ImplStringBuilder append(CharSequence s) {
        stringBuilder.append(s);
        notifyObservers("append", s.toString());
        return this;
    }

    public ImplStringBuilder append(CharSequence s, int start, int end) {
        stringBuilder.append(s, start, end);
        notifyObservers("append", s.subSequence(start, end).toString());
        return this;
    }

    public ImplStringBuilder append(char[] str) {
        stringBuilder.append(str);
        notifyObservers("append", new String(str));
        return this;
    }

    public ImplStringBuilder append(char[] str, int offset, int len) {
        stringBuilder.append(str, offset, len);
        notifyObservers("append", new String(str, offset, len));
        return this;
    }

    public ImplStringBuilder append(boolean b) {
        stringBuilder.append(b);
        notifyObservers("append", String.valueOf(b));
        return this;
    }

    public ImplStringBuilder append(char c) {
        stringBuilder.append(c);
        notifyObservers("append", String.valueOf(c));
        return this;
    }

    public ImplStringBuilder append(int i) {
        stringBuilder.append(i);
        notifyObservers("append", String.valueOf(i));
        return this;
    }

    public ImplStringBuilder append(long lng) {
        stringBuilder.append(lng);
        notifyObservers("append", String.valueOf(lng));
        return this;
    }

    public ImplStringBuilder append(float f) {
        stringBuilder.append(f);
        notifyObservers("append", String.valueOf(f));
        return this;
    }

    public ImplStringBuilder append(double d) {
        stringBuilder.append(d);
        notifyObservers("append", String.valueOf(d));
        return this;
    }

    public ImplStringBuilder insert(int offset, String str) {
        stringBuilder.insert(offset, str);
        notifyObservers("insert", str + " at position " + offset);
        return this;
    }

    public ImplStringBuilder insert(int offset, char c) {
        stringBuilder.insert(offset, c);
        notifyObservers("insert", c + " at position " + offset);
        return this;
    }

    public ImplStringBuilder delete(int start, int end) {
        String deleted = stringBuilder.substring(start, end);
        stringBuilder.delete(start, end);
        notifyObservers("delete", deleted + " from " + start + " to " + end);
        return this;
    }

    public ImplStringBuilder deleteCharAt(int index) {
        char deleted = stringBuilder.charAt(index);
        stringBuilder.deleteCharAt(index);
        notifyObservers("deleteCharAt", String.valueOf(deleted) + " at index " + index);
        return this;
    }

    public ImplStringBuilder replace(int start, int end, String str) {
        String replaced = stringBuilder.substring(start, end);
        stringBuilder.replace(start, end, str);
        notifyObservers("replace", replaced + " replaced with " + str + " from " + start + " to " + end);
        return this;
    }

    public ImplStringBuilder reverse() {
        stringBuilder.reverse();
        notifyObservers("reverse", "string reversed");
        return this;
    }


    //-------------------------------------------------
    public void setLength(int newLength) {
        int oldLength = stringBuilder.length();
        stringBuilder.setLength(newLength);
        notifyObservers("setLength", "length changed from " + oldLength + " to " + newLength);
    }

    public int length() {
        return stringBuilder.length();
    }

    public int capacity() {
        return stringBuilder.capacity();
    }

    public char charAt(int index) {
        return stringBuilder.charAt(index);
    }

    public String substring(int start) {
        return stringBuilder.substring(start);
    }

    public String substring(int start, int end) {
        return stringBuilder.substring(start, end);
    }

    @Override
    public String toString() {
        return stringBuilder.toString();
    }


    //-------------------------------------------------
    @Override
    public void addObserver(ChangeObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(ChangeObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void clearObservers() {
        observers.clear();
    }

    @Override
    public void notifyObservers(String operation, String changedData) {
        for (ChangeObserver observer : observers) {
            observer.onChange(this, operation, changedData);
        }
    }
}
