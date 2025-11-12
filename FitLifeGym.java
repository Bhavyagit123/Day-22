package com.codegnan.oopassignment;

import java.util.Scanner;

public class FitLifeGym {
	int memberId;
    String memberType;

    // Constructor 1: Only ID
    FitLifeGym(int memberId) {
        this.memberId = memberId;
        this.memberType = "";
    }

    // Constructor 2: ID and Type
    FitLifeGym(int memberId, String memberType) {
        this.memberId = memberId;
        this.memberType = memberType;
    }

    // Method 1: hours × 100
    int calculateCalories(int hours) {
        int calories = hours * 100;
        return Math.min(calories, 1000);
    }

    // Method 2: based on type
    int calculateCalories(int hours, String type) {
        type = type.toLowerCase();
        int calories;

        if (type.equals("cardio"))
            calories = hours * 120;
        else if (type.equals("strength"))
            calories = hours * 80;
        else
            calories = hours * 80; // default for unknown

        return Math.min(calories, 1000);
    }

    // Method 3: hours × 100 + 50
    int calculateCaloriesWithBonus(int hours) {
        int calories = hours * 100 + 50;
        return Math.min(calories, 1000);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hours1 = sc.nextInt();
        int hours2 = sc.nextInt();
        String type2 = sc.next();
        int hours3 = sc.nextInt();
        int id1 = sc.nextInt();
        int id2 = sc.nextInt();
        String type3 = sc.next();

        // Creating objects using overloaded constructors
        FitLifeGym m1 = new FitLifeGym(id1);
        FitLifeGym m2 = new FitLifeGym(id2, type3);

        // Calling overloaded methods
        System.out.println(m1.calculateCalories(hours1));
        System.out.println(m1.calculateCalories(hours2, type2));
        System.out.println(m1.calculateCaloriesWithBonus(hours3));

        // Print IDs
        System.out.println(m1.memberId);
        System.out.println(m2.memberId);

        sc.close();
    }

}
