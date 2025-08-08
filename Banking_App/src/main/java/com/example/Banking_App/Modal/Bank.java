package com.example.Banking_App.Modal;

import jakarta.persistence.*;

@Entity
@Table(name = "Bank")
public class Bank {
    @Id
    private long acc_no;
    private String name;
    private int balance;

    public Bank() {
    }

    public long getAcc_no() {
        return acc_no;
    }

    public void setAcc_no(long acc_no) {
        this.acc_no = acc_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public Bank(long acc_no, String name, int balance) {
        this.acc_no = acc_no;
        this.name = name;
        this.balance = balance;
    }
}
