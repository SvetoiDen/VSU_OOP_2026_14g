package ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib.view_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib.Matrix;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib.utils_matrix.AbstractTable;

public class Table implements AbstractTable {

    private final Matrix matrix;
    private int startRow, startCol, endRow, endCol;

    public Table(Matrix matrix, int torow, int tocol, int fromrow, int fromcol) {
        if (matrix == null) throw new IllegalArgumentException("Matrix не может быть null");
        if (torow > fromrow || tocol > fromcol)
            throw new IllegalArgumentException(
                    "torow <= fromrow и tocol <= fromcol: получили " +
                            torow + ".." + fromrow + " x " + tocol + ".." + fromcol);
        if (torow < 0 || tocol < 0 || fromrow >= matrix.getCntRow() || fromcol >= matrix.getCntCol())
            throw new IndexOutOfBoundsException("Границы таблицы выходят за пределы матрицы");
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

    // ===== Позиция =====
    @Override
    public int getRow() {
        return startRow;
    }

    @Override
    public int getCol() {
        return startCol;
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
        if (newStartRow < 0 || newEnd >= matrix.getCntRow())
            throw new IndexOutOfBoundsException("Новая строка вне матрицы: " + newStartRow);
        this.startRow = newStartRow;
        this.endRow = newEnd;
    }

    @Override
    public void setCol(int newStartCol) {
        int w = getWidth();
        int newEnd = newStartCol + w - 1;
        if (newStartCol < 0 || newEnd >= matrix.getCntCol())
            throw new IndexOutOfBoundsException("Новый столбец вне матрицы: " + newStartCol);
        this.startCol = newStartCol;
        this.endCol = newEnd;
    }
    
    @Override
    public Object getValue(int localRow, int localCol) {
        checkLocal(localRow, localCol);
        return matrix.getValue(startRow + localRow, startCol + localCol);
    }

    @Override
    public void setValue(int localRow, int localCol, Object value) {
        checkLocal(localRow, localCol);
        matrix.setValue(startRow + localRow, startCol + localCol, value);
    }

    private void checkLocal(int r, int c) {
        if (r < 0 || r >= getHeight() || c < 0 || c >= getWidth())
            throw new IndexOutOfBoundsException(
                    "Локальные координаты вне таблицы: (" + r + "," + c + ") из " +
                            getHeight() + "x" + getWidth());
    }

    @Override
    public void move(int posrow, int poscol) {
        int h = getHeight();
        int w = getWidth();

        if (posrow < 0 || poscol < 0
                || posrow + h > matrix.getCntRow()
                || poscol + w > matrix.getCntCol())
            throw new IndexOutOfBoundsException(
                    "Целевая позиция выходит за пределы матрицы: (" + posrow + "," + poscol + ")");

        if (posrow == startRow && poscol == startCol) return;

        int newEndRow = posrow + h - 1;
        int newEndCol = poscol + w - 1;

        boolean overlap = !(newEndRow < startRow || posrow > endRow
                || newEndCol < startCol || poscol > endCol);
        if (overlap)
            throw new IllegalStateException(
                    "Нельзя свопнуть: регионы перекрываются. " +
                            "Для сдвига view без swap используйте setRow/setCol.");

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                int r1 = startRow + i, c1 = startCol + j;
                int r2 = posrow + i, c2 = poscol + j;
                Object tmp = matrix.getValue(r1, c1);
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
    public Matrix getMatrix() {
        return matrix;
    }

    @Override
    public Matrix toMatrix() {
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
