package ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib;

import ru.vsu.cs.oop26.g14.zajchikov_d_a.my_set_lib.utils_matrix.ExampleMatrix;

public class Main {
    public static void main(String[] args) {
        Matrix m = new Matrix(20, 10);
        ExampleMatrix.ExampleTableTwo(m);
        System.out.println(m);
    }
}
