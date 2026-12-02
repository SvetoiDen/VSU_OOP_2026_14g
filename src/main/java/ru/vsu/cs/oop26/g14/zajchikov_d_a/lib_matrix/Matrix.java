package ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorIndex;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorNull;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorSize;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.error_matrix.MatrixErrorToFrom;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.utils_matrix.MatrixPrinter;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix.Cell;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix.Col;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix.Row;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.lib_matrix.view_matrix.Table;

import java.util.*;

public class Matrix<T> {

    private T[][] matrix;

    public Matrix(int row, int col) {
        if (row < 0 || col < 0)
            throw new MatrixErrorSize("Размеры не могут быть отрицательными");
        this.matrix = (T[][]) new Object[row][col];
    }

    public Matrix(Matrix<T> other) {
        if (other == null) throw new MatrixErrorNull("Источник не может быть null");
        int r = other.getSizeRow(), c = other.getSizeCol();
        this.matrix = (T[][]) new Object[r][c];
        for (int i = 0; i < r; i++)
            System.arraycopy(other.matrix[i], 0, this.matrix[i], 0, c);
    }

    public int getSizeRow() {
        return matrix.length;
    }
    
    public int getSizeCol() {
        return matrix.length == 0 ? 0 : matrix[0].length;
    }

    public void setRow(int newRow) {
        if (newRow < 0) throw new MatrixErrorIndex("row < 0");
        int curRow = getSizeRow(), curCol = getSizeCol();
        T[][] newMatrix = (T[][]) new Object[newRow][curCol];
        int copyRows = Math.min(newRow, curRow);
        for (int i = 0; i < copyRows; i++)
            System.arraycopy(matrix[i], 0, newMatrix[i], 0, curCol);
        this.matrix = newMatrix;
    }

    public void setCol(int newCol) {
        if (newCol < 0) throw new MatrixErrorIndex("col < 0");
        int curRow = getSizeRow(), curCol = getSizeCol();
        T[][] newMatrix = (T[][]) new Object[curRow][newCol];
        int copyCols = Math.min(newCol, curCol);
        for (int i = 0; i < curRow; i++)
            System.arraycopy(matrix[i], 0, newMatrix[i], 0, copyCols);
        this.matrix = newMatrix;
    }

    protected T[][] getMatrix() {
        return matrix;
    }

    private boolean isOutOfBounds(int r, int c) {
        return r < 0 || r >= getSizeRow() || c < 0 || c >= getSizeCol();
    }

    public T getValue(int r, int c) {
        if (isOutOfBounds(r, c)) return null;
        return matrix[r][c];
    }

    public void setValue(int r, int c, T value) {
        if (isOutOfBounds(r, c))
            throw new MatrixErrorToFrom("Индекс вне диапазона: (" + r + "," + c + ")");
        matrix[r][c] = value;
    }

    public Row<T> getSizeRow(int idx) {
        return new Row<>(this, idx);
    }

    public Col<T> getColumn(int idx) {
        return new Col<>(this, idx);
    }

    public Cell<T> getCell(int r, int c) {
        return new Cell<>(this, r, c);
    }

    public Table<T> getTable(int torow, int tocol, int fromrow, int fromcol) {
        return new Table<>(this, torow, tocol, fromrow, fromcol);
    }

    public List<T> valuesForRow(int r) {
        if (r < 0 || r >= getSizeRow()) throw new MatrixErrorIndex("row=" + r);
        int col = getSizeCol();
        List<T> list = new ArrayList<>(col);
        for (int j = 0; j < col; j++) list.add(matrix[r][j]);
        return list;
    }

    public List<T> valuesForCol(int c) {
        if (c < 0 || c >= getSizeCol()) throw new MatrixErrorIndex("col=" + c);
        int row = getSizeRow();
        List<T> list = new ArrayList<>(row);
        for (int i = 0; i < row; i++) list.add(matrix[i][c]);
        return list;
    }

    public Matrix<T> getRows(int fromInclusive, int toExclusive) {
        return subMatrix(fromInclusive, toExclusive, 0, getSizeCol());
    }

    public Matrix<T> getColumns(int fromInclusive, int toExclusive) {
        return subMatrix(0, getSizeRow(), fromInclusive, toExclusive);
    }

    public Matrix<T> subMatrix(int rowFrom, int rowTo, int colFrom, int colTo) {
        int row = getSizeRow(), col = getSizeCol();
        if (rowFrom < 0 || rowTo > row || rowFrom > rowTo)
            throw new MatrixErrorToFrom("Неверный диапазон строк: " + rowFrom + ".." + rowTo);
        if (colFrom < 0 || colTo > col || colFrom > colTo)
            throw new MatrixErrorToFrom("Неверный диапазон столбцов: " + colFrom + ".." + colTo);
        Matrix<T> res = new Matrix<>(rowTo - rowFrom, colTo - colFrom);
        for (int i = rowFrom; i < rowTo; i++)
            for (int j = colFrom; j < colTo; j++)
                res.matrix[i - rowFrom][j - colFrom] = matrix[i][j];
        return res;
    }

    public List<Integer> findRowsByColumnValue(int c, T value) {
        int row = getSizeRow();
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < row; i++)
            if (Objects.equals(matrix[i][c], value)) res.add(i);
        return res;
    }

    public List<Integer> findColumnsByRowValue(int r, T value) {
        int col = getSizeCol();
        List<Integer> res = new ArrayList<>();
        for (int j = 0; j < col; j++)
            if (Objects.equals(matrix[r][j], value)) res.add(j);
        return res;
    }

    public void sortByColumn(int c, Comparator<? super T> comparator) {
        if (c < 0 || c >= getSizeCol()) throw new MatrixErrorIndex("col=" + c);
        final int cc = c;
        Arrays.sort(matrix, (T[] r1, T[] r2) -> comparator.compare(r1[cc], r2[cc]));
    }

    public void sortByColumn(int c, boolean ascending) {
        if (c < 0 || c >= getSizeCol()) throw new MatrixErrorIndex("col=" + c);
        final int cc = c, dir = ascending ? 1 : -1;
        Arrays.sort(matrix, (T[] r1, T[] r2) -> dir * compareValues(r1[cc], r2[cc]));
    }

    public void sortByRow(int r, Comparator<? super T> comparator) {
        if (r < 0 || r >= getSizeRow()) throw new MatrixErrorIndex("row=" + r);
        int col = getSizeCol();
        Integer[] order = new Integer[col];
        for (int j = 0; j < col; j++) order[j] = j;
        Arrays.sort(order, (a, b) -> comparator.compare(matrix[r][a], matrix[r][b]));

        T[][] newMatrix = (T[][]) new Object[getSizeRow()][col];
        for (int i = 0; i < getSizeRow(); i++)
            for (int j = 0; j < col; j++)
                newMatrix[i][j] = matrix[i][order[j]];
        matrix = newMatrix;
    }

    public void sortByRow(int r, boolean ascending) {
        if (r < 0 || r >= getSizeRow()) throw new IndexOutOfBoundsException("row=" + r);
        final int dir = ascending ? 1 : -1;
        sortByRow(r, (a, b) -> dir * compareValues(a, b));
    }

    public static int compareValues(Object a, Object b) {
        if (a == b) return 0;
        if (a == null) return 1;
        if (b == null) return -1;
        if (a instanceof Number && b instanceof Number) {
            return Double.compare(((Number) a).doubleValue(), ((Number) b).doubleValue());
        }
        if (a instanceof String && b instanceof String) {
            return ((String) a).compareTo((String) b);
        }
        if (a instanceof Comparable && a.getClass().isInstance(b)) {
            try {
                Comparable<Object> ca = (Comparable<Object>) a;
                return ca.compareTo(b);
            } catch (ClassCastException ignored) {
                // fall through
            }
        }
        int byClass = a.getClass().getName().compareTo(b.getClass().getName());
        if (byClass != 0) return byClass;
        return String.valueOf(a).compareTo(String.valueOf(b));
    }

    public Map<T, List<Integer>> groupRowsByColumn(int c) {
        if (c < 0 || c >= getSizeCol()) throw new MatrixErrorIndex("col=" + c);
        int row = getSizeRow();
        Map<T, List<Integer>> groups = new LinkedHashMap<>();
        for (int i = 0; i < row; i++)
            groups.computeIfAbsent(matrix[i][c], k -> new ArrayList<>()).add(i);
        return groups;
    }

    public Map<T, List<Integer>> groupColumnsByRow(int r) {
        if (r < 0 || r >= getSizeRow()) throw new MatrixErrorIndex("row=" + r);
        int col = getSizeCol();
        Map<T, List<Integer>> groups = new LinkedHashMap<>();
        for (int j = 0; j < col; j++)
            groups.computeIfAbsent(matrix[r][j], k -> new ArrayList<>()).add(j);
        return groups;
    }

    @Override
    public String toString() {
        return MatrixPrinter.buildTable(this);
    }
}