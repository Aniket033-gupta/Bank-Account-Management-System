package com.bank;

import java.util.ArrayList;
public class BankManager {

 public static void main(String[] args) {

     ArrayList<BankAccount> accounts = new ArrayList<>();

     BankAccount savings = new SavingsAccount("12345", "Maran", 0.02);
     BankAccount checking = new CheckingAccount("67890", "Maran", 500.00);

     accounts.add(savings);
     accounts.add(checking);

     System.out.println("Initial Account Details");
     for (BankAccount acc : accounts) {
         System.out.println(acc.getAccountDetails());
     }
     savings.deposit(200);       
     checking.withdraw(100);    

     for (BankAccount acc : accounts) {
         if (acc instanceof SavingsAccount) {
             ((SavingsAccount) acc).applyInterest();
         }
     }

     System.out.println("Account Details After Transactions");
     for (BankAccount acc : accounts) {
         System.out.println(acc.getAccountDetails());
     }
 }
}

