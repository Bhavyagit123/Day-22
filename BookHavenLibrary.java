package com.codegnan.oopassignment;

import java.util.Scanner;

public class BookHavenLibrary {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);


		// Input for method 1
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) arr[i] = sc.nextInt();


		// Input for method 2
		int pri = sc.nextInt();
		String type = sc.next();


		// Input for method 3
		int n2 = sc.nextInt();
		int[] arr2 = new int[n2];
		for (int i = 0; i < n2; i++) arr2[i] = sc.nextInt();


		// Constructors input
		int id1 = sc.nextInt();
		int id2 = sc.nextInt();
		String type2 = sc.next();


		// Create Book objects (demonstrate overloaded constructors)
		Book b1 = new Book(id1);
		Book b2 = new Book(id2, type2);


		// Call overloaded methods
		int out1 = b1.compute(arr); // Method 1: array sum
		int out2 = b1.compute(pri, type); // Method 2: single priority adjusted
		int out3 = b1.compute(arr2, 5); // Method 3: array sum + 5


		// Print outputs
		System.out.println(out1);
		System.out.println(out2);
		System.out.println(out3);
		System.out.println(b1.getId());
		System.out.println(b2.getId());


		sc.close();
		}
		}


		class Book {
		private int id;
		private String type;
		private static final int CAP = 100;


		// Constructor 1: ID only
		public Book(int id) {
		this.id = id;
		}


		// Constructor 2: ID and type
		public Book(int id, String type) {
		this.id = id;
		this.type = type;
		}


		public int getId() {
		return id;
		}


		// Method 1: sum of array, capped
		public int compute(int[] arr) {
		int sum = 0;
		for (int v : arr) sum += v;
		return cap(sum);
		}


		// Method 2: single priority adjusted by type
		public int compute(int priority, String type) {
		if ("new".equalsIgnoreCase(type)) {
		priority += 5;
		} else { // assume "classic"
		priority += 3;
		}
		return cap(priority);
		}


		// Method 3: array sum + extra (5)
		public int compute(int[] arr, int extra) {
		int sum = 0;
		for (int v : arr) sum += v;
		sum += extra;
		return cap(sum);
		}


		private int cap(int v) {
		if (v > CAP) return CAP;
		if (v < 0) return 0;
		return v;
		}

}
