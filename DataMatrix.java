package com.codegnan.oopassignment;

import java.util.Scanner;

public class DataMatrix {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read dimensions
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        // Read matrix
        int[][] mat = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                mat[r][c] = sc.nextInt();
            }
        }

        // Row and column indices to query
        int rowIndex = sc.nextInt();
        int colIndex = sc.nextInt();

        // Constructor inputs
        int id1 = sc.nextInt();
        int id2 = sc.nextInt();
        int rows2 = sc.nextInt(); // second constructor optionally gets row count

        // Create Matrix objects using overloaded constructors
        Matrix m1 = new Matrix(id1);
        Matrix m2 = new Matrix(id2, rows2);

        // Provide matrix data to object (m1 will perform the queries)
        m1.setData(mat);

        // Call overloaded methods:
        // - max() -> entire matrix
        // - max(int rowIndex) -> specified row
        // - max(boolean isColumn, int index) -> when isColumn==true it finds column max
        int maxAll = m1.max();
        int maxRow = m1.max(rowIndex);
        int maxCol = m1.max(true, colIndex);

        // Output results
        System.out.println(maxAll);
        System.out.println(maxRow);
        System.out.println(maxCol);
        System.out.println(m1.getId());
        System.out.println(m2.getId());

        sc.close();
    }
}

/**
 * Matrix class demonstrating:
 *  - Overloaded constructors: Matrix(int id) and Matrix(int id, int rowsCount)
 *  - Overloaded methods named `max`:
 *      max()                 -> max of entire matrix
 *      max(int rowIndex)     -> max of a specific row
 *      max(boolean, int idx) -> when first param is true => column idx max,
 *                               when false => treated as row (not used here)
 *
 * Caps reported values at CAP (1_000_000) as required.
 */
class Matrix {
    private int id;
    private Integer rowsCount; // optional info from constructor 2
    private int[][] data;
    private static final int CAP = 1_000_000;

    // Constructor 1: id only
    public Matrix(int id) {
        this.id = id;
    }

    // Constructor 2: id and rows count (optional metadata)
    public Matrix(int id, int rowsCount) {
        this.id = id;
        this.rowsCount = rowsCount;
    }

    public int getId() {
        return id;
    }

    // Setter for the actual matrix data (main reads matrix and passes it here)
    public void setData(int[][] mat) {
        // shallow copy reference is fine for this problem
        this.data = mat;
    }

    // Overloaded method 1: max of entire matrix
    public int max() {
        if (data == null || data.length == 0) return Integer.MIN_VALUE;
        int currentMax = Integer.MIN_VALUE;
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (data[r][c] > currentMax) currentMax = data[r][c];
            }
        }
        return cap(currentMax);
    }

    // Overloaded method 2: max in a specified row
    public int max(int rowIndex) {
        if (data == null || rowIndex < 0 || rowIndex >= data.length) return Integer.MIN_VALUE;
        int currentMax = Integer.MIN_VALUE;
        for (int c = 0; c < data[rowIndex].length; c++) {
            if (data[rowIndex][c] > currentMax) currentMax = data[rowIndex][c];
        }
        return cap(currentMax);
    }

    // Overloaded method 3: boolean flag + index -> used here to get column max when flag==true
    public int max(boolean isColumn, int index) {
        if (!isColumn) {
            // fallback to row behavior (not required by problem but provided for completeness)
            return max(index);
        }
        if (data == null || data.length == 0 || index < 0 || index >= data[0].length) return Integer.MIN_VALUE;
        int currentMax = Integer.MIN_VALUE;
        for (int r = 0; r < data.length; r++) {
            if (data[r][index] > currentMax) currentMax = data[r][index];
        }
        return cap(currentMax);
    }

    // Cap only the upper bound as specified (values can be negative)
    private int cap(int value) {
        if (value > CAP) return CAP;
        return value;
    }

}
