package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.Matrix;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix.Col;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix.Row;

public interface AbstractTable {
    void move(int posrow, int poscol);

    int getHeight();

    int getWidth();

    Row getRow();

    void setRow(int newStartRow);

    Col getCol();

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
