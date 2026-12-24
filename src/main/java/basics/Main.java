package basics;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
//        BankAccount acc = new BankAccount("rahul", new BigDecimal("999999"));
//        acc.deposit(new BigDecimal("500"));
//        System.out.println(acc);

        Shape circle = new Circle(2);
        Shape rectangle = new Rectangle(5, 4);

        System.out.println(circle);
        System.out.println(rectangle);

        List<Shape> shapes = List.of(new Circle(5), new Rectangle(4, 6));
        double totalArea = 0;
        for (Shape shape : shapes) {
            System.out.println(shape);

            totalArea += shape.area();
        }

        System.out.println("Total area: " + String.format("%.2f", totalArea));
    }

}
