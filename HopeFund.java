package com.codegnan.oopassignment;

import java.util.Scanner;

public class HopeFund {
	int donorId;
    String donorType;

    // Constructor 1: ID only
    HopeFund(int donorId) {
        this.donorId = donorId;
        this.donorType = "";
    }

    // Constructor 2: ID and type
    HopeFund(int donorId, String donorType) {
        this.donorId = donorId;
        this.donorType = donorType;
    }

    // Method 1: donation × 2
    int match(int donation) {
        int result = donation * 2;
        return Math.min(result, 10000);
    }

    // Method 2: based on type
    int match(int donation, String type) {
        type = type.toLowerCase();
        int result;

        if (type.equals("individual"))
            result = donation * 3;
        else if (type.equals("corporate"))
            result = donation * 4;
        else
            result = donation * 4; // default corporate for unknown types

        return Math.min(result, 10000);
    }

    // Method 3: donation × 2 + 100
    int matchWithBonus(int donation) {
        int result = donation * 2 + 100;
        return Math.min(result, 10000);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int d1 = sc.nextInt();          // donation for method 1
        int d2 = sc.nextInt();          // donation2 for method 2
        String type2 = sc.next();       // type for method 2
        int d3 = sc.nextInt();          // donation for method 3
        int id1 = sc.nextInt();         // id for constructor 1
        int id2 = sc.nextInt();         // id for constructor 2
        String type3 = sc.next();       // type for constructor 2

        HopeFund h1 = new HopeFund(id1);
        HopeFund h2 = new HopeFund(id2, type3);

        System.out.println(h1.match(d1));
        System.out.println(h1.match(d2, type2));
        System.out.println(h1.matchWithBonus(d3));
        System.out.println(h1.donorId);
        System.out.println(h2.donorId);

        sc.close();
    }

}
