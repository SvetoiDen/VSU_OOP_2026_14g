package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.Matrix;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix.Col;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix.Row;

public interface AbstractTable<T> {
    void move(int posrow, int poscol);

    int getHeight();

    int getWidth();

    void setRow(int newStartRow);

    void setCol(int newStartCol);

    int getStartRow();

    int getStartCol();

    int getEndRow();

    int getEndCol();

    T getValue(int localRow, int localCol);

    void setValue(int localRow, int localCol, T value);

    Matrix<T> getMatrix();

    Matrix<T> toMatrix();
}