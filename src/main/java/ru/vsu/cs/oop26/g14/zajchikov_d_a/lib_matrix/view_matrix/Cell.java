package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.Matrix;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorIndex;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorNull;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix.AbstractCell;

public class Cell<T> implements AbstractCell<T> {

    private final Matrix<T> matrix;
    private int row;
    private int col;

    public Cell(Matrix<T> matrix, int row, int col) {
        if (matrix == null) throw new MatrixErrorNull("Matrix не может быть null");
        checkRow(row);
        checkCol(col);
        this.matrix = matrix;
        this.row = row;
        this.col = col;
    }

    private void checkRow(int r) {
        if (r < 0 || r >= matrix.getSizeRow())
            throw new MatrixErrorIndex("row=" + r);
    }

    private void checkCol(int c) {
        if (c < 0 || c >= matrix.getSizeCol())
            throw new MatrixErrorIndex("col=" + c);
    }

    @Override
    public T getValue() {
        return matrix.getValue(row, col);
    }

    @Override
    public void setValue(T value) {
        matrix.setValue(row, col, value);
    }

    @Override
    public int getCellRow() {
        return row;
    }

    @Override
    public int getCellCol() {
        return col;
    }

    @Override
    public void setCellRow(int newRow) {
        checkRow(newRow);
        this.row = newRow;
    }

    @Override
    public void setCellCel(int newCol) {
        checkCol(newCol);
        this.col = newCol;
    }

    public void move(int newRow, int newCol) {
        checkRow(newRow);
        checkCol(newCol);
        if (newRow == this.row && newCol == this.col) return;

        T tmp = matrix.getValue(this.row, this.col);
        matrix.setValue(this.row, this.col, matrix.getValue(newRow, newCol));
        matrix.setValue(newRow, newCol, tmp);

        this.row = newRow;
        this.col = newCol;
    }

    public void moveRow(boolean up) {
        int target = up ? row - 1 : row + 1;
        if (target < 0 || target >= matrix.getSizeRow()) return;
        move(target, col);
    }

    public void moveCol(boolean left) {
        int target = left ? col - 1 : col + 1;
        if (target < 0 || target >= matrix.getSizeCol()) return;
        move(row, target);
    }

    @Override
    public String toString() {
        return "Cell(" + row + "," + col + ")=" + getValue();
    }
}
