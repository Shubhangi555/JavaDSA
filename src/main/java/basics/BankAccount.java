/**
 * Day 06: Exceptions (try/catch/finally, throw, checked vs unchecked).
 * Practice: custom InsufficientBalanceException for BankAccount withdrawals.
 * Takeaway: throw specific exceptions and catch them where they can be handled.
 */

package basics;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

public class BankAccount {

    // Private fields (Encapsulation)
    private final String owner;
    private BigDecimal balance;

    // Constructor
    public BankAccount(String owner, BigDecimal balance) {
        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.owner = owner;
        this.balance = balance.setScale(2, RoundingMode.HALF_UP);
    }

    // Getter for owner
    public String getOwner() {
        return owner;
    }

    // Getter for balance
    public BigDecimal getBalance() {
        return balance;
    }
    // Deposit method
    public boolean deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        } else {
            balance = balance.add(amount);
            return true;
        }
    }

    // Withdraw method
    public void withdraw(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal must be greater than zero");
        }
        if(amount.compareTo(balance) > 0){
            throw new InsufficientBalanceException("Insufficient balance");
        }
            balance = balance.subtract(amount);
    }

    // Display account details
    @Override
    public String toString() {
        return "Owner: " + owner + ", Balance: " + balance;
    }

    // Main method
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Shubhangi", new BigDecimal("1000"));
        account.deposit(new BigDecimal("500.50"));
        System.out.println(account);  // Owner: Shubhangi, Balance: 1200.50

        // ArthmeticException
        System.out.println(Divide.safeDivide(10, 2));

        //NullPointerException
        String s = null;
        try{
            System.out.println(s.length());
        }catch (NullPointerException e){
            System.out.println("NullPointer caught " + e.getMessage());
        }finally {
            System.out.println("Done");
        }

        // IndexOutOfBounds

        List<String> list = Arrays.asList("Apple", "Banana", "Kiwi");

        try{
            System.out.println(list.get(5));
        }catch (IndexOutOfBoundsException e){
            System.out.println("IndexOutOfBoundsException caught" + e.getMessage());
        }

        account.deposit(new BigDecimal("1000"));

        try{
            account.withdraw(new BigDecimal("300000"));
            System.out.println("withdrawal successful");
        }catch (InsufficientBalanceException e){
            System.out.println("Error " + e.getMessage());
        }

        System.out.println(account);
    }

}
