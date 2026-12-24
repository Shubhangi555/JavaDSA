package basics;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        List<Shape> shapes = List.of(new Circle(5), new Rectangle(4, 6));

        for(Shape shape : shapes){
            System.out.println(shape);
        }

        for(Shape shape: shapes){
            if(shape instanceof Resizable r){
                r.scale(2);
            }
        }

        for(Shape shape : shapes){
            System.out.println(shape);
        }
    }

}
