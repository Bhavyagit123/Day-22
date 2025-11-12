package com.codegnan.oopassignment;

public class BankAccount {
	private double balance;

    // Constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Deposit by cash
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Cash deposit of ₹" + amount + " completed.");
    }

    // Deposit by cheque
    public void deposit(double amount, String chequeNumber) {
        balance += amount;
        System.out.println("Cheque deposit of ₹" + amount + " completed. Cheque No: " + chequeNumber);
    }

    // Deposit by online transfer
    public void deposit(double amount, String transactionID, String bankName) {
        balance += amount;
        System.out.println("Online transfer of ₹" + amount + " from " + bankName + " completed. Transaction ID: " + transactionID);
    }

    // Show final balance
    public void showBalance() {
        System.out.println("Final Account Balance: ₹" + balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(5000); // Opening balance

        account.deposit(2000);                         // Cash
        account.deposit(1500, "CHQ98745");             // Cheque
        account.deposit(3000, "TXN561234", "SBI Bank"); // Online

        account.showBalance(); // Display final balance
    }

}
