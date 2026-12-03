package com.microservices;

public class SavingAccount extends Account{
    private double minimumBalance;

    public SavingAccount(int accountNumber,
                         String accountHolderName,
                         double balance,
                         double minimumBalance) {

        super(accountNumber, accountHolderName, balance);
        this.minimumBalance = minimumBalance;
    }
public double getMinimumBalance() {
        return minimumBalance;
}
@Override
    public void withdraw(double amount){
        if(amount<=0){
            System.out.println("Invalid amount");
        }else if(getBalance()-amount<minimumBalance){
            System.out.println("minimal balance must be maintain");
        }else{
            super.withdraw(amount);
        }
}
}
