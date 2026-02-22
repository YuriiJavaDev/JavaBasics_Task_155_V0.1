package com.yurii.pavlenko;

import java.util.Scanner;

/**
 * Basic calculator performing integer arithmetic based on user-provided operators.
 */
public class Solution {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        // Input gathering
        System.out.println("Enter first integer:");
        int a = console.nextInt();

        System.out.println("Enter second integer:");
        int b = console.nextInt();

        System.out.println("Enter operation (+, -, *, /):");
        char op = console.next().charAt(0);

        // Result initialization
        int result = 0;
        boolean isOperationValid = true;

        // Selection of operation via switch
        switch (op) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b != 0) {
                    result = a / b;
                } else {
                    System.out.println("Error: Division by zero");
                    isOperationValid = false;
                }
                break;
            default:
                System.out.println("Unknown operation");
                isOperationValid = false;
                break;
        }

        // Output logic
        if (isOperationValid) {
            System.out.println("Result: " + result);
        }

        console.close();
    }
}