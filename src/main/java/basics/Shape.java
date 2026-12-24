/**
 * Day 04: Inheritance (extends, super) and runtime polymorphism (@Override).
 * Practice: Circle and Rectangle override area() and are looped as parent-type objects.
 * Takeaway: the variable type decides what I can call; the object type decides what runs.
 */

package basics;

public class Shape {
    protected String name;

    public Shape(String name){
        this.name = name;
    }

    public double area(){
        return 0;
    }

    public double perimeter(){
        return 0;
    }

    @Override
    public String toString(){
        return name + " with area: " + String.format("%.2f", area()) + " and permeter is: " + String.format("%.2f", perimeter());
    }
}


