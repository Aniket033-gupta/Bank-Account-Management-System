package com.bank;

public class CheckingAccount extends BankAccount {
 private double overdraftLimit;

 public CheckingAccount(String accountNumber, String accountHolderName, double overdraftLimit) {
     super(accountNumber, accountHolderName); // call parent constructor
     this.overdraftLimit = overdraftLimit;
 }

 @Override
 public void withdraw(double amount) {
     if (amount <= 0) {
         System.out.println("Invalid withdrawal amount");
     } else if (getBalance() - amount >= -overdraftLimit) {
         setBalance(getBalance() - amount);
         if (getBalance() < 0) {
             System.out.println("Overdraft used");
         }
     } else {
         System.out.println("Overdraft limit exceeded");
     }
 }
@Override
 public String getAccountDetails() {
     return "Checking Account #" + getAccountNumber()
             + ", Balance: $" + String.format("%.2f", getBalance())
             + ", Limit: $" + String.format("%.2f", overdraftLimit);
 }
}

