package com.codegnan.oopassignment;

import java.util.Scanner;

public class TechProj {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);


		// Input for method 1
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
		arr[i] = sc.nextInt();
		}


		// Input for method 2
		int hours = sc.nextInt();
		String priority = sc.next();


		// Input for method 3
		int n2 = sc.nextInt();
		int[] arr2 = new int[n2];
		for (int i = 0; i < n2; i++) {
		arr2[i] = sc.nextInt();
		}


		// Input for constructors
		int id1 = sc.nextInt();
		int id2 = sc.nextInt();
		String priority2 = sc.next();


		// Create objects using overloaded constructors
		Task t1 = new Task(id1);
		Task t2 = new Task(id2, priority2);


		// Call overloaded methods
		int total1 = t1.compute(arr); // Method 1: array sum
		int total2 = t1.compute(hours, priority); // Method 2: adjust single task hours
		int total3 = t1.compute(arr2, 20); // Method 3: array sum + 20


		// Output results
		System.out.println(total1);
		System.out.println(total2);
		System.out.println(total3);
		System.out.println(t1.getId());
		System.out.println(t2.getId());
		}
		}


		class Task {
		private int id;
		private String priority;
		private static final int CAP = 1000;


		// Constructor 1: ID only
		public Task(int id) {
		this.id = id;
		}


		// Constructor 2: ID and priority
		public Task(int id, String priority) {
		this.id = id;
		this.priority = priority;
		}


		public int getId() {
		return id;
		}


		// Method 1: compute total hours from array
		public int compute(int[] arr) {
		int sum = 0;
		for (int val : arr) {
		sum += val;
		}
		return cap(sum);
		}


		// Method 2: compute adjusted hours based on priority
		public int compute(int hours, String priority) {
		double result;
		if (priority.equalsIgnoreCase("high")) {
		result = hours * 1.2;
		} else {
		result = hours * 0.8;
		}
		return cap((int)Math.floor(result));
		}


		// Method 3: compute array sum + extra
		public int compute(int[] arr, int extra) {
		int sum = 0;
		for (int val : arr) {
		sum += val;
		}
		sum += extra;
		return cap(sum);
		}


		// Cap results at 1000
		private int cap(int value) {
		if (value > CAP) return CAP;
		return value;
		}

}
