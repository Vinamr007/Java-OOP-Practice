package com.microservices;

public interface Transaction {
    void deposite(double amount);
    void withdraw(double amount);
}
