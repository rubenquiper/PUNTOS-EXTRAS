package com.example;

// This class has intentional CheckStyle violations

// VIOLATION: Class name should start with uppercase (should be BadClass)
public class badClass {
    
    // VIOLATION: Method name should be in camelCase (should be calculateSum)
    public int CalculateSum(int a, int b) {
        // VIOLATION: Local variable should be in camelCase (should be result)
        int Result = a + b;
        return Result;
    }
    
    // VIOLATION: Method name should be in camelCase (should be printMessage)
    public void PrintMessage(String message) {
        // VIOLATION: Local variable should be in camelCase (should be formattedMessage)
        String FormattedMessage = "Message: " + message;
        System.out.println(FormattedMessage);
    }
    
    // This method follows the rules
    public int calculateProduct(int x, int y) {
        int result = x * y;
        return result;
    }
}
