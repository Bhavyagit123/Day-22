package com.codegnan.oopassignment;

import java.util.Scanner;

import com.codegnan.oopexamples.Employee;

public class WorkWell {
	int id;
    String role;

    // Constructor 1: ID only
    WorkWell(int id) {
        this.id = id;
        this.role = "";
    }

    // Constructor 2: ID and Role
    WorkWell(int id, String role) {
        this.id = id;
        this.role = role;
    }

    // Method 1: hours × 20
    int computePay(int hours) {
        int pay = hours * 20;
        return Math.min(pay, 1000);
    }

    // Method 2: staff → hours × 15, manager → hours × 25
    int computePay(int hours, String role) {
        int pay;
        if (role.equalsIgnoreCase("staff")) {
            pay = hours * 15;
        } else {
            // Invalid or manager defaults to manager rate
            pay = hours * 25;
        }
        return Math.min(pay, 1000);
    }

    // Method 3: hours × 20 + 30
    int computePayExtra(int hours) {
        int pay = (hours * 20) + 30;
        return Math.min(pay, 1000);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hours = sc.nextInt();
        int hours2 = sc.nextInt();
        String role = sc.next();
        int hours3 = sc.nextInt();
        int id1 = sc.nextInt();
        int id2 = sc.nextInt();
        String role2 = sc.next();

        WorkWell e1 = new WorkWell(id1);
        WorkWell e2 = new WorkWell(id2, role2);

        System.out.println(e1.computePay(hours));
        System.out.println(e1.computePay(hours2, role));
        System.out.println(e1.computePayExtra(hours3));
        System.out.println(e1.id);
        System.out.println(e2.id);
    }


}
