package com.alibaba.lsmengine.utils;

public class ErrorHandlingUtils {
    public static void handleException(Exception e) {
        // Handle the exception, e.g., log it, throw it, etc.
        System.err.println("Error occurred: " + e.getMessage());
    }
}