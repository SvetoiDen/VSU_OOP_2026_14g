package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix;

import java.util.Comparator;
import java.util.List;

public interface AbstractRow<T> {
    void move(int idx, boolean left_or_right);
    T getValue(int idx);
    void sort();
    void sort(Comparator<? super T> comparator);
    void setValue(int idx, T value);

    int size();
    AbstractCell<T> getCell(int idx);
    List<T> toList();
}