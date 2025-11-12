package com.codegnan.oopassignment;

import java.util.Scanner;

public class MusicFestDiscount {
	private int ticketId;
    private String type; // optional

    // Constructor 1: id only
    public MusicFestDiscount(int ticketId) {
        this.ticketId = ticketId;
        this.type = "";
    }

    // Constructor 2: id and type
    public MusicFestDiscount(int ticketId, String type) {
        this.ticketId = ticketId;
        this.type = type;
    }

    // Method 1: array sum * 0.1
    public static int discount(int[] prices) {
        if (prices == null || prices.length == 0) return 0;
        long sum = 0;
        for (int p : prices) sum += p;
        double d = Math.floor(sum * 0.1);
        return cap((int) d);
    }

    // Method 2: single price and type (early -> 0.2, regular -> 0.05)
    public static int discount(int price, String type) {
        double rate;
        if ("early".equalsIgnoreCase(type)) rate = 0.2;
        else rate = 0.05; // treat anything else as regular (default)
        double d = Math.floor(price * rate);
        return cap((int) d);
    }

    // Method 3: array sum * 0.1 + 20 (floor the final result)
    public static int discount(int[] prices, int bonus) {
        if (prices == null || prices.length == 0) {
            double d = Math.floor(bonus); // though bonus is int
            return cap((int) d);
        }
        long sum = 0;
        for (int p : prices) sum += p;
        double d = Math.floor(sum * 0.1 + bonus);
        return cap((int) d);
    }

    // cap helper
    private static int cap(int val) {
        if (val > 1000) return 1000;
        if (val < 0) return 0;
        return val;
    }

    public int getTicketId() {
        return ticketId;
    }

    // main to read input and produce outputs
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Method 1 input
        int n = sc.nextInt();
        int[] prices1 = new int[n];
        for (int i = 0; i < n; i++) prices1[i] = sc.nextInt();

        // Method 2 input: price and type
        int price2 = sc.nextInt();
        String type2 = sc.next();

        // Method 3 input: n2 then n2 prices
        int n2 = sc.nextInt();
        int[] prices3 = new int[n2];
        for (int i = 0; i < n2; i++) prices3[i] = sc.nextInt();

        // Constructor inputs
        int id1 = sc.nextInt();
        int id2 = sc.nextInt();
        String typeForConstructor2 = sc.next();

        // Compute discounts
        int d1 = discount(prices1);
        int d2 = discount(price2, type2);
        int d3 = discount(prices3, 20); // bonus is 20

        // Create objects to show constructor behavior and print IDs
        MusicFestDiscount t1 = new MusicFestDiscount(id1);
        MusicFestDiscount t2 = new MusicFestDiscount(id2, typeForConstructor2);

        // Output as specified
        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
        System.out.println(t1.getTicketId());
        System.out.println(t2.getTicketId());

        sc.close();
    }

}
