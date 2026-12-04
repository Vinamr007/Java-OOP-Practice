package com.microservices;

public class InsufficentBalanceException extends RuntimeException{
    public InsufficentBalanceException(String message){
        super(message);
    }
}
