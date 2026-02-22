# Smartwatch Calculator (JavaBasics_Task_155_V0.1)

## 📖 Description
This project implements a lightweight calculator designed for a smartwatch interface. It processes two integer inputs and a mathematical operator, demonstrating how to use the `switch` statement with the `char` data type to branch logic based on symbols.

## 📋 Requirements Compliance
- **Task**: Perform addition, subtraction, multiplication, or integer division.
- **Input**: Two integers and one operator character (`+`, `-`, `*`, `/`).
- **Mechanism**: `switch` statement on a `char` variable.
- **Handling**: Integrated "Unknown operation" message for unsupported symbols.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
- **Character Extraction**: Used `console.next().charAt(0)` to reliably capture the operator even if the user provides a string.
- **Integer Arithmetic**: Division is handled as integer division as per requirements.
- **Error Handling**: The `default` case handles invalid operators, and the `result` variable is initialized to handle potential compilation errors regarding uninitialized variables.

## 📋 Expected result
```text
Enter first integer:
10
Enter second integer:
5
Enter operation (+, -, *, /):
*
Result: 50
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        System.out.println("Enter first integer:");
        int a = console.nextInt();
        System.out.println("Enter second integer:");
        int b = console.nextInt();
        System.out.println("Enter operation (+, -, *, /):");
        char op = console.next().charAt(0);

        int result = 0;
        boolean isOperationValid = true;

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

        if (isOperationValid) {
            System.out.println("Result: " + result);
        }

        console.close();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
