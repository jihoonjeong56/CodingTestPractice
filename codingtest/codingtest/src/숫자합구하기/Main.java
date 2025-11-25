package 숫자합구하기;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String sNum = sc.next();

        char[] arr = sNum.toCharArray();
        int sum = 0;
        for (char c : arr) {
            sum += c - '0';
        }
        System.out.println(sum);
    }
}
