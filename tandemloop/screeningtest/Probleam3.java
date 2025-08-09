package com.tandemloop.screeningtest;

import java.util.Scanner;

public class Probleam3 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int limit = (n % 2 == 0) ? n - 1 : n; // Even → one less, Odd → same
        for (int i = 1; i <= limit; i += 2) {
            System.out.print(i + (i < limit ? ", " : ""));
        }
    }
}
