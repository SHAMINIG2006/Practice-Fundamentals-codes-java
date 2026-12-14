import java.util.*;

class Solution {
    public static boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        int original = x;
        int r = 0;

        while (x > 0) {
            int digit = x % 10;
            r = r * 10 + digit;
            x /= 10;
        }

        return r == original;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        boolean result = isPalindrome(x);
        System.out.println(result);
    }
}
