//Object Updation
// LAB 11 : 3. Write a Java program to create a BankAccount class with balance. Update the balance after deposit using object passing

class BankAccount {
    double balance;

    // Constructor to initialize the account with a balance
    BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
}

public class AccountManager {

    // This method accepts the BankAccount object and a deposit amount
    // It updates the balance directly inside the object
    static void deposit(BankAccount account, double amount) {
        System.out.println("Processing deposit of: " + amount);
        account.balance = account.balance + amount;
    }

    public static void main(String[] args) {
        // 1. Create a BankAccount object
        BankAccount myAcc = new BankAccount(2000.0);
        
        System.out.println("Balance Before Deposit: " + myAcc.balance);

        // 2. Pass the object to the deposit method
        deposit(myAcc, 750.50);

        // 3. The balance is now updated in the original object
        System.out.println("Balance After Deposit:  " + myAcc.balance);
    }
}