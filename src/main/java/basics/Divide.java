package basics;

public class Divide {
    static int safeDivide(int a, int b){
        try{
            int result = a/b;
            return result;
        }catch (ArithmeticException e){
            System.out.println("cannot divide by zero: " + e.getMessage());
            return 0;
        }finally {
            System.out.println("Always runs");
        }
    }
}
