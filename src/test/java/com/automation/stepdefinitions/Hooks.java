package com.automation.stepdefinitions;

import com.automation.utils.BrowserManager;
import com.automation.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Cucumber hooks for setup and teardown
 */
public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("Starting scenario: " + scenario.getName());
        BrowserManager.initializeBrowser();
        System.out.println("Browser initialized successfully");
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                System.out.println("Scenario failed: " + scenario.getName());
                // Capture screenshot on failure
                String screenshotBase64 = ScreenshotUtil.captureScreenshotBase64(scenario.getName());
                if (!screenshotBase64.isEmpty()) {
                    scenario.attach(screenshotBase64.getBytes(), "image/png", "Screenshot");
                    System.out.println("Screenshot attached to failed scenario");
                }
                
                // Also save screenshot to file
                String screenshotPath = ScreenshotUtil.captureScreenshot(scenario.getName());
                System.out.println("Screenshot saved to: " + screenshotPath);
            } else {
                System.out.println("Scenario passed: " + scenario.getName());
            }
        } catch (Exception e) {
            System.err.println("Error in tearDown: " + e.getMessage());
        } finally {
            BrowserManager.closeBrowser();
            System.out.println("Browser closed successfully");
        }
    }
}
