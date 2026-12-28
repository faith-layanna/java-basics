package java_basics.palindrome;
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
        String s = "level";
        String m = "java";
        String n = "nathan";
        String t = "nattan";

        System.out.println(s + ": " + isPalindrome(s));
        System.out.println(m + ": " + isPalindrome(m));
        System.out.println(n + ": " + isPalindrome(n));
        System.out.println(t + ": " + isPalindrome(t));
    }
}