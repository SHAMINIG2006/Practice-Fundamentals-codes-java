import java.util.*;

class Solution {
    public static int secondHighest(String s) {
        int largest = -1;
        int second = -1;

        char[] str = s.toCharArray();

        for (char c : str) {
            int rt = Character.isDigit(c) ? Character.getNumericValue(c) : -1;

            if (rt > largest) {
                second = largest;
                largest = rt;
            }
            else if (second < rt && largest != rt) {
                second = rt;
            }
        }

        return second;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int result = secondHighest(s);
        System.out.println(result);
    }
}
