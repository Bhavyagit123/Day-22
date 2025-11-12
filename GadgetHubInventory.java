package com.codegnan.oopassignment;

import java.util.Scanner;

public class GadgetHubInventory {
	// Inventory class demonstrating constructor overloading and method overloading
        private int inventoryId;
        private String category; // optional

        // Constructor 1: id only
        public GadgetHubInventory(int inventoryId) {
            this.inventoryId = inventoryId;
            this.category = ""; // unspecified
        }

        // Constructor 2: id and category
        public GadgetHubInventory(int inventoryId, String category) {
            this.inventoryId = inventoryId;
            this.category = category;
        }

        public int getInventoryId() {
            return inventoryId;
        }

        // Method 1: total from an array of prices (sum, capped at 10000)
        public static int totalPrice(int[] prices) {
            if (prices == null) return 0;
            long sum = 0;
            for (int p : prices) {
                sum += p;
                if (sum > 10000) return 10000; // early cap
            }
            return (int) Math.min(sum, 10000);
        }

        // Method 2: single price with category
        // electronics -> price * 1.1
        // appliances -> price * 1.2
        // invalid categories default to electronics calculation
        public static int totalPrice(int price, String category) {
            double multiplier = 1.1; // default electronics
            if (category != null) {
                String c = category.trim().toLowerCase();
                if (c.equals("electronics")) multiplier = 1.1;
                else if (c.equals("appliances")) multiplier = 1.2;
                else multiplier = 1.1; // default
            }
            double result = price * multiplier;
            int rounded = (int) Math.round(result);
            return Math.min(rounded, 10000);
        }

        // Method 3: array of prices + a fixed bonus (here specified as +100)
        // Signature differs from method1 to allow overloading
        public static int totalPrice(int[] prices, int bonus) {
            if (prices == null) return Math.min(bonus, 10000);
            long sum = 0;
            for (int p : prices) {
                sum += p;
                if (sum + bonus > 10000) return 10000; // early cap
            }
            long total = sum + bonus;
            return (int) Math.min(total, 10000);
        }

    // main reads input and prints outputs as required
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Method 1 input
        int n = sc.nextInt();
        int[] prices1 = new int[n];
        for (int i = 0; i < n; i++) prices1[i] = sc.nextInt();

        // Method 2 input (single price + category)
        int price2 = sc.nextInt();
        String category2 = sc.next();

        // Method 3 input (n2 and list)
        int n2 = sc.nextInt();
        int[] prices3 = new int[n2];
        for (int i = 0; i < n2; i++) prices3[i] = sc.nextInt();

        // Constructor inputs
        int id1 = sc.nextInt();
        int id2 = sc.nextInt();
        String categoryForId2 = sc.next();

        sc.close();

        // Compute results
        int result1 = GadgetHubInventory.totalPrice(prices1);
        int result2 = GadgetHubInventory.totalPrice(price2, category2);
        int result3 = GadgetHubInventory.totalPrice(prices3, 100); // add bonus 100

        // Create Inventory instances (to demonstrate constructors) and fetch IDs
        GadgetHubInventory inv1 = new GadgetHubInventory(id1);
        GadgetHubInventory inv2 = new GadgetHubInventory(id2, categoryForId2);

        // Output as specified
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(inv1.getInventoryId());
        System.out.println(inv2.getInventoryId());
    }

}
