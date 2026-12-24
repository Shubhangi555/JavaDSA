/**
 * Day 05: Abstract classes (shared state and code) and interfaces (can-do contracts).
 * Practice: abstract Shape with a Resizable interface, checked using instanceof.
 * Takeaway: neither can be created with new, but both can be used as variable types.
 */

package basics;

public abstract class Shape {
    protected String name;

    public Shape(String name){
        this.name = name;
    }

    public abstract double area();

    public abstract double perimeter();

    @Override
    public String toString(){
        return name + " with area: " + String.format("%.2f", area()) + " and permeter is: " + String.format("%.2f", perimeter());
    }
}


