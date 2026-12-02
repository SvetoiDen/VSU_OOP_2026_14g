package ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib.utils_matrix.ExampleMatrix;
import ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib.view_matrix.Table;

public class Main {
    public static void main(String[] args) {
        Matrix m = new Matrix(20, 10);
        ExampleMatrix.ExampleTableTwo(m);
        System.out.println(m);

        Table t1 = m.getTable(0,0, 3, 3);
        System.out.println(t1);
    }
}
