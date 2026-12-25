package basics;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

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

        BankAccount account = new BankAccount("Shubhangi", new BigDecimal("20000"));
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
