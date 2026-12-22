/**
 * Day 03: Classes, objects, constructors and encapsulation.
 * Practice: BankAccount with private fields, validation and guarded deposit/withdraw.
 * Takeaway: private fields are class-only, so change state through methods with rules.
 */

package basics;

import java.math.BigDecimal;
import java.math.RoundingMode;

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
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        } else {
            balance = balance.add(amount);
            return true;
        }
    }

    // Withdraw method
    public boolean withdraw(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0 || amount.compareTo(balance) > 0) {
            return false;
        } else {
            balance = balance.subtract(amount);
            return true;
        }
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
        System.out.println(account.withdraw(new BigDecimal("2000"))); // false
        System.out.println(account.withdraw(new BigDecimal("300")));  // true
        System.out.println(account);  // Owner: Shubhangi, Balance: 1200.50
    }
}
