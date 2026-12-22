/**
 * Day 01: Strings, == (same object) vs .equals() (same text), and immutability.
 * Practice: null-safe username check that ignores case and surrounding spaces.
 * Takeaway: guard against null first, and store the result of String methods.
 */

package basics;

public class LoginChecker {
    public static boolean isValidUsername(String input, String expected){
        if (input == null) {
            return false;
        }
        return input.trim().equalsIgnoreCase(expected);
    }
    public static void main(String[] args){
        System.out.println(isValidUsername("   Admin ", "admin"));
        System.out.println(isValidUsername("guest", null));
        System.out.println(isValidUsername(null, null));
        System.out.println(isValidUsername("guest", "Guest"));
        System.out.println(isValidUsername("guest", "admin"));
    }

}

