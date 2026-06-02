package com.example;

// This class follows all CheckStyle rules

public class GoodClass {
    
    // Method name in camelCase - CORRECT
    public int calculateSum(int a, int b) {
        // Local variable in camelCase - CORRECT
        int result = a + b;
        return result;
    }
    
    // Method name in camelCase - CORRECT
    public void printMessage(String message) {
        // Local variable in camelCase - CORRECT
        String formattedMessage = "Message: " + message;
        System.out.println(formattedMessage);
    }
    
    // Method name in camelCase - CORRECT
    public int calculateProduct(int x, int y) {
        int result = x * y;
        return result;
    }
}
