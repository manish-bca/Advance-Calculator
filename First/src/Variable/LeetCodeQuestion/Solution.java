package LeetCodeQuestion;
import java.util.Scanner;

/*  Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value
            to go outside the signed 32-bit integer range [-2 power of 31, 2 power of 31 - 1], then return 0.

Assume the environment does not allow you to store 64-bit integers (signed or unsigned).    */
class Solution {
    public int reverse(int x) {
        int result = 0;
        while (x != 0) {
            int digit = x % 10;
            x = x / 10;
            if (result > Integer.MAX_VALUE / 10 || (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            if (result < Integer.MIN_VALUE / 10 || (result == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
            result = result * 10 + digit;
        }
        return result;
    }
}
class Main {
    public static void main(String[] args) {
        Solution obj1 = new Solution();
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1 = scan.nextInt();
        obj1.reverse(num1);


        //2147483647
        //-2147483648
    }
}