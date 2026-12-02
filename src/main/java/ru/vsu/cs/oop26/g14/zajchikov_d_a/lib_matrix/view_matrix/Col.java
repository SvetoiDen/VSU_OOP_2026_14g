package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.Matrix;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorIndex;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorNull;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix.AbstractCell;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix.AbstractCol;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Col<T> implements AbstractCol<T> {

    private final Matrix<T> matrix;
    private final int col;

    public Col(Matrix<T> matrix, int col) {
        if (matrix == null) throw new MatrixErrorNull("Matrix не может быть null");
        if (col < 0 || col >= matrix.getSizeCol()) throw new MatrixErrorIndex("col=" + col);
        this.matrix = matrix;
        this.col = col;
    }

    @Override
    public int size() {
        return matrix.getSizeRow();
    }

    @Override
    public T getValue(int idx) {
        check(idx);
        return matrix.getValue(idx, col);
    }

    @Override
    public void setValue(int idx, T v) {
        check(idx);
        matrix.setValue(idx, col, v);
    }

    @Override
    public AbstractCell<T> getCell(int i) {
        check(i);
        return new Cell<>(matrix, i, col);
    }

    @Override
    public List<T> toList() {
        int n = size();
        List<T> list = new ArrayList<>(n);
        for (int i = 0; i < n; i++) list.add(getValue(i));
        return list;
    }

    private void check(int idx) {
        if (idx < 0 || idx >= size()) throw new MatrixErrorIndex("idx=" + idx);
    }

    @Override
    public void move(int idx, boolean up_or_down) {
        check(idx);
        int target = up_or_down ? idx - 1 : idx + 1;
        if (target < 0 || target >= size()) return;
        swapRows(idx, target);
    }

    @Override
    public void sort() {
        matrix.sortByColumn(col, true);
    }

    @Override
    public void sort(Comparator<? super T> cmp) {
        matrix.sortByColumn(col, cmp);
    }

    private void swapRows(int r1, int r2) {
        int cols = matrix.getSizeCol();
        for (int j = 0; j < cols; j++) {
            T a = matrix.getValue(r1, j);
            T b = matrix.getValue(r2, j);
            matrix.setValue(r1, j, b);
            matrix.setValue(r2, j, a);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size(); i++) {
            sb.append(getValue(i));
            if (i < size() - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }
}