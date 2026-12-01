package ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib.utils_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib.Matrix;

public interface AbstractTable {
    void move(int posrow, int poscol);

    int getHeight();

    int getWidth();

    int getRow();

    void setRow(int newStartRow);

    int getCol();

    void setCol(int newStartCol);

    int getStartRow();

    int getStartCol();

    int getEndRow();

    int getEndCol();

    Object getValue(int localRow, int localCol);

    void setValue(int localRow, int localCol, Object value);

    Matrix getMatrix();

    Matrix toMatrix();
}
