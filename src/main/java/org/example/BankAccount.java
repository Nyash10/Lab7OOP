package org.example;

public class BankAccount {
    private String Name;
    private String AccNo;
    private double balance;

    public BankAccount(String AccNo, String Name, double balance)
    {
    if(balance <= 0){
        throw new IllegalArgumentException("Balance must be greater than 0.");
    }
        this.AccNo = AccNo;
        this.Name = Name;
        this.balance = balance;
    }

    public BankAccount() {

    }

    public String getAccNo() {
        return AccNo;
    }

    public String getName() {
        return Name;
    }

    public double getBalance() {
       return balance;
    }
}
