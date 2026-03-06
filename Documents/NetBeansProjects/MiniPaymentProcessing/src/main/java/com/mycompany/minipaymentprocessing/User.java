/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minipaymentprocessing;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author haans
 */
public class User {  //look into private and public.
   
    /*
    
    *Use setters
    *Create a setter method to set a User and their balance
    *Create a setter method to set a user's 
    * balance
    * PhoneNumber
    * Name
    
    */
    
    private int id;
    private String name;
    private String phoneNumber;
    private double balance;
    // Relationship: One User -> Many Transactions
    private List<Transaction> transactions = new ArrayList<>();
    
    // Getters
     public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    
    public String getNumber(){
        return "260" + phoneNumber;
    }
    public Double getBalance(){
        return balance;
    }
    
    public User getUser(){
//        User user = new User();
       return this;
    }
    
    // Setters
    public void setId(int newId){
        if(newId <= 0){
        throw new IllegalArgumentException("Number Has to be gretter than 0");
        }
        this.id = newId;
    }
        
    public void setName(String newName){
        this.name = newName;
    }
    
    public void setNumber(String newNumber){
        this.phoneNumber = newNumber;
    }
    public void setBalance(Double newBalance){
        this.balance = newBalance;
    }
    public void setUser(int id, String name, String phoneNumber, double balance){
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.balance = balance;    
    }
    
    
    

    //public User(){} 
//  public User(int id, String name, String phoneNumber, double balance) {
//      
//        this.id = id;
//        this.name = name;
//        this.phoneNumber = phoneNumber;
//        this.balance = balance;
//    }
//  
//    public User() {
//        id = 1;
//        name = "wana";
//        phoneNumber = "35467778";
//        balance = 1000.00;
//    }
//    
    
    public double deposit(double amount) {
        //how can I shorten this
        balance += amount;
        return balance;

    }

    public Double withdraw(double amount) {

//        if (balance == 0 || balance < 0) {
// example of short circuting
 //       }

        if (balance >= amount) {      //improved this
            balance -= amount;
            return balance;
        } else {
            throw new IllegalArgumentException("Insufficient funds");
        }

    }

    public double checkBalance() {
        return balance;
    }
    
    public List<Transaction> getTransactions(){
        return transactions;
    }
    
    public void addTransaction(Transaction transaction){
        transactions.add(transaction);
    }
    
    @Override
    public String toString() {
        return "User{" + "id=" + id + ", name=" + name + ", phoneNumber=" + phoneNumber + ", balance=" + balance + ", transactions=" + transactions +'}';
    }
    
    public static void main(String[] agrs) {
        User user1 = new User();
        user1.setUser(1, "wana","260950003991", 10.00 );

        User user2 = new User();
        user2.setUser(2, "Katrina","260950000000", 50.00 );
        

        Transaction res1 = new Transaction("TXN_1", 1, 2, 100.00, LocalDateTime.now());
        Transaction res1_ = new Transaction("TXN_3", 1, 2, 1000.00, LocalDateTime.now());
        Transaction res2 = new Transaction("TXN_2", 2, 1, 500.00, LocalDateTime.now());
        
        // Save transaction in users
        user1.addTransaction(res1);
        user1.addTransaction(res1_);
        user2.addTransaction(res2);

        System.out.println(user1);
       // System.out.println(user2);

        res1.markSuccess();
        res1_.markFailed();
        res2.markSuccess();
        
        System.out.println("After SUCCESS:");

        System.out.println(user1);
        
    
      //  System.out.println(user2);
      //  user.setUser(0, "Katrina", "970000000", 10.00);
//        user.setName("Katrina");
//        user.setNumber("950000000");
//        user.setBalance(5.00);
        

//        System.out.println(user.deposit(50.8));
//        System.out.println(user.withdraw(20.5));
////        System.out.println(user.withdraw(150.8));
//        System.out.println(user.checkBalance());
//        System.out.println(user.withdraw(0));
    }

}
