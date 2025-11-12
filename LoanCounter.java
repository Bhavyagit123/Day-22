package com.codegnan.oopassignment;

import java.util.Scanner;

public class LoanCounter {
	 // Overloaded methods to compute loans
    // Method 1: sum of array
    public static int computeLoans(int[] arr) {
        if (arr == null) return 0;
        int sum = 0;
        for (int v : arr) {
            sum += v;
        }
        return Math.min(sum, 1000);
    }

    // Method 2: single count adjusted by type
    public static int computeLoans(int count, String type) {
        if (type == null) type = "";
        int result = count;
        if (type.equalsIgnoreCase("fiction")) {
            result = count + 1;
        } else if (type.equalsIgnoreCase("non-fiction")) {
            result = count + 2;
        } else {
            // default to non-fiction behavior if unknown (as examples used default to manager/ corporate earlier)
            result = count + 2;
        }
        return Math.min(result, 1000);
    }

    // Method 3: array sum + extra (here extra = 10)
    public static int computeLoans(int[] arr, int extra) {
        if (arr == null) return Math.min(extra, 1000);
        int sum = 0;
        for (int v : arr) sum += v;
        sum += extra;
        return Math.min(sum, 1000);
    }

    // Book class with overloaded constructors
    static class Book {
        private int id;
        private String type;

        public Book(int id) {
            this.id = id;
            this.type = "";
        }

        public Book(int id, String type) {
            this.id = id;
            this.type = type;
        }

        public int getId() {
            return id;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read for method 1
        int n = Integer.parseInt(sc.nextLine().trim());
        int[] arr1 = new int[n];
        if (n > 0) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            for (int i = 0; i < n; i++) arr1[i] = Integer.parseInt(parts[i]);
        } else {
            // still consume line if present
            sc.nextLine();
        }

        // Read for method 2
        String line2 = sc.nextLine().trim();
        String[] p2 = line2.split("\\s+");
        int count2 = Integer.parseInt(p2[0]);
        String type2 = p2.length > 1 ? p2[1] : "";

        // Read for method 3: n2 and n2 numbers
        String[] n2parts = sc.nextLine().trim().split("\\s+");
        int n2;
        int[] arr3;
        if (n2parts.length == 1) {
            // n2 on its own line -> next line has elements
            n2 = Integer.parseInt(n2parts[0]);
            arr3 = new int[n2];
            if (n2 > 0) {
                String[] elems = sc.nextLine().trim().split("\\s+");
                for (int i = 0; i < n2; i++) arr3[i] = Integer.parseInt(elems[i]);
            }
        } else {
            // n2 and elements are on same line
            n2 = Integer.parseInt(n2parts[0]);
            arr3 = new int[n2];
            for (int i = 0; i < n2; i++) arr3[i] = Integer.parseInt(n2parts[i + 1]);
        }

        // Read constructor inputs
        int id1 = Integer.parseInt(sc.nextLine().trim());
        String lastLine = sc.nextLine().trim();
        String[] lastParts = lastLine.split("\\s+");
        int id2 = Integer.parseInt(lastParts[0]);
        // String typeForCtor = lastParts.length > 1 ? lastParts[1] : ""; // not needed further

        sc.close();

        // Call overloaded methods
        int result1 = computeLoans(arr1);
        int result2 = computeLoans(count2, type2);
        int result3 = computeLoans(arr3, 10);

        // Create books (constructors)
        Book b1 = new Book(id1);
        Book b2 = new Book(id2, (lastParts.length > 1 ? lastParts[1] : ""));

        // Output
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(b1.getId());
        System.out.println(b2.getId());
        }

}
