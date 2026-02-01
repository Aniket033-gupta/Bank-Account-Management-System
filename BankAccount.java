package com.bank;
public abstract class BankAccount {
 private String accountNumber;
 private String accountHolderName;
 private double balance;

 public BankAccount(String accountNumber, String accountHolderName) {
     this.accountNumber = accountNumber;
     this.accountHolderName = accountHolderName;
     this.balance = 0.0;
 }
 public String getAccountNumber() {
     return accountNumber;
 }

 public String getAccountHolderName() {
     return accountHolderName;
 }

 public double getBalance() {
     return balance;
 }

 public void deposit(double amount) {
     if (amount > 0) {
         balance += amount;
     } else {
         System.out.println("Invalid deposit amount");
     }
 }

 public void withdraw(double amount) {
     if (amount <= 0) {
         System.out.println("Invalid withdrawal money");
     } else if (amount > balance) {
         System.out.println("Insufficient balance in your account");
     } else {
         balance -= amount;
     }
 }

 protected void setBalance(double balance) {
     this.balance = balance;
 }

 public abstract String getAccountDetails();
}
