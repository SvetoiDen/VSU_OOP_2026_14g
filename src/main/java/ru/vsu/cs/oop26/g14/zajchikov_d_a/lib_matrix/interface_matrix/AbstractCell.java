package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix;

public interface AbstractCell {
    Object getValue();
    void setValue(Object value);
    int getRow();
    int getCol();
    void move(int new_row, int new_col);
}
