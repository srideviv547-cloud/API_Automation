package org.restassured.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Logger utility class for consistent logging across the framework
 */
public class Logger {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void info(String message) {
        System.out.println(getTimestamp() + " [INFO] " + message);
    }

    public static void debug(String message) {
        System.out.println(getTimestamp() + " [DEBUG] " + message);
    }

    public static void warn(String message) {
        System.out.println(getTimestamp() + " [WARN] " + message);
    }

    public static void error(String message) {
        System.err.println(getTimestamp() + " [ERROR] " + message);
    }

    public static void error(String message, Exception e) {
        System.err.println(getTimestamp() + " [ERROR] " + message);
        e.printStackTrace();
    }

    public static void success(String message) {
        System.out.println(getTimestamp() + " [✓ SUCCESS] " + message);
    }

    public static void testStart(String testName) {
        System.out.println("\n" + getTimestamp() + " [TEST START] ========== " + testName + " ==========");
    }

    public static void testEnd(String testName) {
        System.out.println(getTimestamp() + " [TEST END] ========== " + testName + " ==========\n");
    }

    public static void separator() {
        System.out.println("================================================================");
    }

    private static String getTimestamp() {
        return LocalDateTime.now().format(formatter);
    }
}

