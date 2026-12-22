package basics;

import java.math.BigDecimal;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
        BankAccount acc = new BankAccount("rahul", new BigDecimal("999999"));
        acc.deposit(new BigDecimal("500"));
        System.out.println(acc);
        }

    }
