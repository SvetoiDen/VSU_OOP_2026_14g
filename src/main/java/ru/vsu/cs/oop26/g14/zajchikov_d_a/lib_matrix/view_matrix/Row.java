package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.Matrix;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorIndex;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorNull;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix.AbstractCell;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix.AbstractRow;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Row<T> implements AbstractRow<T> {

    private final Matrix<T> matrix;
    private final int row;

    public Row(Matrix<T> matrix, int row) {
        if (matrix == null) throw new MatrixErrorNull("Matrix не может быть null");
        if (row < 0 || row >= matrix.getSizeRow()) throw new MatrixErrorIndex("row=" + row);
        this.matrix = matrix;
        this.row = row;
    }

    @Override
    public int size() {
        return matrix.getSizeCol();
    }

    @Override
    public T getValue(int idx) {
        check(idx);
        return matrix.getValue(row, idx);
    }

    @Override
    public void setValue(int idx, T v) {
        check(idx);
        matrix.setValue(row, idx, v);
    }

    @Override
    public AbstractCell<T> getCell(int i) {
        check(i);
        return new Cell<>(matrix, row, i);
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
    public void move(int idx, boolean left_or_right) {
        check(idx);
        int target = left_or_right ? idx - 1 : idx + 1;
        if (target < 0 || target >= size()) return;
        swapCols(idx, target);
    }

    @Override
    public void sort() {
        matrix.sortByRow(row, true);
    }

    @Override
    public void sort(Comparator<? super T> cmp) {
        matrix.sortByRow(row, cmp);
    }

    private void swapCols(int c1, int c2) {
        int rows = matrix.getSizeRow();
        for (int i = 0; i < rows; i++) {
            T a = matrix.getValue(i, c1);
            T b = matrix.getValue(i, c2);
            matrix.setValue(i, c1, b);
            matrix.setValue(i, c2, a);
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