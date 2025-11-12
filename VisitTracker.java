package com.codegnan.oopassignment;

import java.util.Scanner;

public class VisitTracker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);


		// Input for method 1
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
		arr[i] = sc.nextInt();
		}


		// Input for method 2
		int count = sc.nextInt();
		String type = sc.next();


		// Input for method 3
		int n2 = sc.nextInt();
		int[] arr2 = new int[n2];
		for (int i = 0; i < n2; i++) {
		arr2[i] = sc.nextInt();
		}


		// Input for constructors
		int id1 = sc.nextInt();
		int id2 = sc.nextInt();
		String type2 = sc.next();


		// Constructor calls
		Exhibit e1 = new Exhibit(id1);
		Exhibit e2 = new Exhibit(id2, type2);


		// Method calls
		int total1 = e1.compute(arr); // method 1
		int total2 = e1.compute(count, type); // method 2
		int total3 = e1.compute(arr2, 50); // method 3


		// Output
		System.out.println(total1);
		System.out.println(total2);
		System.out.println(total3);
		System.out.println(e1.getId());
		System.out.println(e2.getId());
		}
		}


		class Exhibit {
		private int id;
		private String type;
		private static final int CAP = 1000;


		// Constructor 1: ID only
		public Exhibit(int id) {
		this.id = id;
		}


		// Constructor 2: ID and type
		public Exhibit(int id, String type) {
		this.id = id;
		this.type = type;
		}


		public int getId() {
		return id;
		}


		// Method 1: total from array
		public int compute(int[] arr) {
		int sum = 0;
		for (int val : arr) {
		sum += val;
		}
		return cap(sum);
		}


		// Method 2: count +10 (permanent) or +20 (temporary)
		public int compute(int count, String type) {
		if (type.equalsIgnoreCase("permanent")) {
		count += 10;
		} else {
		count += 20;
		}
		return cap(count);
		}


		// Method 3: array sum +50
		public int compute(int[] arr, int add) {
		int sum = 0;
		for (int val : arr) {
		sum += val;
		}
		sum += add;
		return cap(sum);
		}


		// Cap values at 1000
		private int cap(int value) {
		if (value > CAP) return CAP;
		return value;
		}
	}


