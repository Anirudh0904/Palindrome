// File name: Palindrome.java
public class Palindrome {
    public static boolean isPalindrome(int x) {
        // Negative numbers are not palindromes
        if (x < 0) {
            return false;
        }
        
        int original = x;
        int reversed = 0;
        
        // Reverse the number
        while (x > 0) {
            int digit = x % 10;
            reversed = reversed * 10 + digit;
            x /= 10;
        }
        
        return original == reversed;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println("121: " + isPalindrome(121));  // true
        System.out.println("123: " + isPalindrome(123));  // false  
        System.out.println("10: " + isPalindrome(10));    // false
        System.out.println("-121: " + isPalindrome(-121)); // false
        System.out.println("0: " + isPalindrome(0));      // true
    }
}
