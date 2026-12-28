package java_basics.palindrome;
import java.util.Scanner;
public class Palindrome {
    public static boolean isPalindrome(String s) {
        int n = s.length();
        for (int i = 0, j = n-1; i < n/2 ; i++, j--) {
            if (s.charAt(i) != s.charAt(j))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int t;
        System.out.print("Enter number of test case: ");
        t = scan.nextInt();
        while (t != 0) {
            System.out.print("Enter a string: ");
            String s = scan.next();
            System.out.println(s + ": " + isPalindrome(s));
            t--;
        }
        scan.close();
    }
}