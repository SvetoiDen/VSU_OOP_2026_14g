package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix;

public interface AbstractCell<T> {
    T getValue();
    void setValue(T value);
    int getCellRow();
    int getCellCol();
    void setCellRow(int newRow);
    void setCellCel(int newCol);
    void move(int new_row, int new_col);
}
