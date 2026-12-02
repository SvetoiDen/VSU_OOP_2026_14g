package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.Matrix;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorIndex;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorMove;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorNull;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorToFrom;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.interface_matrix.AbstractTable;

public class Table<T> implements AbstractTable<T> {

    private final Matrix<T> matrix;
    private int startRow, startCol, endRow, endCol;

    public Table(Matrix<T> matrix, int torow, int tocol, int fromrow, int fromcol) {
        if (matrix == null) throw new MatrixErrorNull("Matrix не может быть null");
        if (torow > fromrow || tocol > fromcol)
            throw new IllegalArgumentException(
                    "torow <= fromrow и tocol <= fromcol: получили " +
                            torow + ".." + fromrow + " x " + tocol + ".." + fromcol);
        if (torow < 0 || tocol < 0 || fromrow >= matrix.getSizeRow() || fromcol >= matrix.getSizeCol())
            throw new MatrixErrorToFrom("Границы таблицы выходят за пределы матрицы");
        this.matrix = matrix;
        this.startRow = torow;
        this.endRow = fromrow;
        this.startCol = tocol;
        this.endCol = fromcol;
    }

    @Override
    public int getHeight() {
        return endRow - startRow + 1;
    }

    @Override
    public int getWidth() {
        return endCol - startCol + 1;
    }

    @Override
    public int getStartRow() {
        return startRow;
    }

    @Override
    public int getStartCol() {
        return startCol;
    }

    @Override
    public int getEndRow() {
        return endRow;
    }

    @Override
    public int getEndCol() {
        return endCol;
    }

    @Override
    public void setRow(int newStartRow) {
        int h = getHeight();
        int newEnd = newStartRow + h - 1;
        if (newStartRow < 0 || newEnd >= matrix.getSizeRow())
            throw new MatrixErrorIndex("Новая строка вне матрицы: " + newStartRow);
        this.startRow = newStartRow;
        this.endRow = newEnd;
    }

    @Override
    public void setCol(int newStartCol) {
        int w = getWidth();
        int newEnd = newStartCol + w - 1;
        if (newStartCol < 0 || newEnd >= matrix.getSizeCol())
            throw new MatrixErrorIndex("Новый столбец вне матрицы: " + newStartCol);
        this.startCol = newStartCol;
        this.endCol = newEnd;
    }

    @Override
    public T getValue(int localRow, int localCol) {
        checkLocal(localRow, localCol);
        return matrix.getValue(startRow + localRow, startCol + localCol);
    }

    @Override
    public void setValue(int localRow, int localCol, T value) {
        checkLocal(localRow, localCol);
        matrix.setValue(startRow + localRow, startCol + localCol, value);
    }

    private void checkLocal(int r, int c) {
        if (r < 0 || r >= getHeight() || c < 0 || c >= getWidth())
            throw new MatrixErrorIndex(
                    "Локальные координаты вне таблицы: (" + r + "," + c + ") из " +
                            getHeight() + "x" + getWidth());
    }

    @Override
    public void move(int posrow, int poscol) {
        int h = getHeight(), w = getWidth();
        if (posrow < 0 || poscol < 0
                || posrow + h > matrix.getSizeRow() || poscol + w > matrix.getSizeCol())
            throw new MatrixErrorIndex(
                    "Целевая позиция выходит за пределы матрицы: (" + posrow + "," + poscol + ")");

        if (posrow == startRow && poscol == startCol) return;

        int newEndRow = posrow + h - 1, newEndCol = poscol + w - 1;

        boolean overlap = !(newEndRow < startRow || posrow > endRow
                || newEndCol < startCol || poscol > endCol);
        if (overlap)
            throw new MatrixErrorMove(
                    "Нельзя свопнуть: регионы перекрываются. " +
                            "Для сдвига view без swap используйте setRow/setCol.");

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                int r1 = startRow + i, c1 = startCol + j;
                int r2 = posrow + i, c2 = poscol + j;
                T tmp = matrix.getValue(r1, c1);
                matrix.setValue(r1, c1, matrix.getValue(r2, c2));
                matrix.setValue(r2, c2, tmp);
            }
        }

        this.startRow = posrow;
        this.endRow = newEndRow;
        this.startCol = poscol;
        this.endCol = newEndCol;
    }

    @Override
    public Matrix<T> getMatrix() {
        return matrix;
    }

    @Override
    public Matrix<T> toMatrix() {
        return matrix.subMatrix(startRow, endRow + 1, startCol, endCol + 1);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Table [").append(startRow).append("..").append(endRow).append("]x[")
                .append(startCol).append("..").append(endCol).append("]\n");
        for (int i = 0; i < getHeight(); i++) {
            for (int j = 0; j < getWidth(); j++)
                sb.append(getValue(i, j)).append("\t|\t");
            sb.append("\n");
        }
        return sb.toString();
    }
}