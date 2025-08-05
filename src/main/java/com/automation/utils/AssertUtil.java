package com.automation.utils;

import org.testng.Assert;

/**
 * Custom assertion utility for Cucumber tests
 */
public class AssertUtil {
    
    /**
     * Assert that a condition is true and capture screenshot if it fails
     */
    public static void assertTrue(boolean condition, String message) {
        if (!condition) {
            // Capture screenshot immediately after logging the failure
            try {
                String screenshot = ScreenshotUtil.captureScreenshot("assertion_failure");
                System.out.println("Screenshot captured at: " + screenshot);
            } catch (Exception e) {
                System.out.println("Could not capture screenshot: " + e.getMessage());
            }
            
            // Now throw the assertion error
            Assert.fail(message);
        }
    }
    
    /**
     * Assert that a condition is false and capture screenshot if it fails
     */
    public static void assertFalse(boolean condition, String message) {
        assertTrue(!condition, message);
    }
    
    /**
     * Assert that an object is not null and capture screenshot if it fails
     */
    public static void assertNotNull(Object object, String message) {
        assertTrue(object != null, message);
    }
    
    /**
     * Assert that two objects are equal and capture screenshot if they are not
     */
    public static void assertEquals(Object actual, Object expected, String message) {
        if ((actual == null && expected != null) || 
            (actual != null && !actual.equals(expected))) {
            try {
                String screenshot = ScreenshotUtil.captureScreenshot("assertion_failure");
                System.out.println("Screenshot captured at: " + screenshot);
            } catch (Exception e) {
                System.out.println("Could not capture screenshot: " + e.getMessage());
            }
            Assert.fail(message + " - Expected: " + expected + ", Actual: " + actual);
        }
    }
    
    /**
     * Assert that a string contains expected text
     */
    public static void assertContains(String actual, String expected, String message) {
        assertTrue(actual != null && actual.contains(expected), 
                  message + " - Expected '" + expected + "' to be contained in '" + actual + "'");
    }
}
