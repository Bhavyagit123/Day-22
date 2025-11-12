package com.codegnan.oopassignment;

import java.util.Scanner;

public class CoffeeDiscount {
	int amount;
    String type;

    // Constructor 1
    CoffeeDiscount(int amount) {
        this.amount = amount;
        this.type = "regular"; 
    }

    // Constructor 2
    CoffeeDiscount(int amount, String type) {
        this.amount = amount;
        this.type = type;
    }

    // Method 1: Discount based only on amount → 10%
    double getDiscount(int amount) {
        double discount = amount * 0.10;
        return Math.min(discount, 100);
    }

    // Method 2: Discount based on amount and customer type
    double getDiscount(int amount, String type) {
        double discount;
        if(type.equalsIgnoreCase("regular")) {
            discount = amount * 0.05;
        } else { 
            discount = amount * 0.15;
        }
        return Math.min(discount, 100);
    }

    // Method 3: Discount based on amount with bonus → (10% + 5)
    double getDiscountBonus(int amount) {
        double discount = (amount * 0.10) + 5;
        return Math.min(discount, 100);
    }

    void showAmount() {
        System.out.println(amount);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int amount1 = sc.nextInt();
        int amount2 = sc.nextInt();
        String type1 = sc.next();
        int amount3 = sc.nextInt();
        int amount4 = sc.nextInt();
        int amount5 = sc.nextInt();
        String type2 = sc.next();

        CoffeeDiscount cd = new CoffeeDiscount(amount4);
        CoffeeDiscount cd2 = new CoffeeDiscount(amount5, type2);

        // Method outputs
        System.out.println((int)cd.getDiscount(amount1));
        System.out.println((int)cd.getDiscount(amount2, type1));
        System.out.println((int)cd.getDiscountBonus(amount3));

        // Constructor outputs
        cd.showAmount();
        cd2.showAmount();
    }

}
