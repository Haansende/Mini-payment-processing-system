/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minipaymentprocessing;

/**
 *
 * @author haans
 */
import java.time.*;

public class Transaction {
    private String transactionId;
    private int senderId;
    private int receiverId;
    private double amount;
    private String transactionStatus;
    private LocalDateTime timeStamp;
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String newId) {
        this.transactionId = newId;
    }
    
    public int getSenderId() {
        return senderId;
    }
    
    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }
    
    public int getReceiverId() {
        return receiverId;
    }
    
    public void setReceierId(int receiverId) {
        this.receiverId = receiverId;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double newAmount) {
        this.amount = newAmount;
    }
    
    public String getTransactionStatus() {
        return transactionStatus;
    }
    
    public void setTransactionStatus(String newTransactionStatus) {
        this.transactionStatus = newTransactionStatus;
    }
    
//    public Transaction getCurrentTransaction(){
//    return this;
//    }
    public Transaction(String transId, int senderId, int receivId, Double amt, LocalDateTime dateTime ){
        this.transactionId=transId;
        this.receiverId=receivId;
        this.senderId=senderId;
        this.amount=amt;
        this.transactionStatus = "PENDING";
        this.timeStamp=dateTime;
    }
    
    public void markSuccess(){
       this.transactionStatus = "SUCCESS";
    }
    public void markFailed(){
       this.transactionStatus = "FAILED";
    }
        
    @Override
    public String toString() {
        return "Transaction{" + "id=" + transactionId + ", sender=" + senderId + ", receiver=" + receiverId + ", trans_amt=" + amount + ", status=" + transactionStatus + ", date_time="+ timeStamp + '}';
    }
      
}
