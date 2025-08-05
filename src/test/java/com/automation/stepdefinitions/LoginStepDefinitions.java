package com.automation.stepdefinitions;

import com.automation.pages.LoginPage;
import com.automation.pages.DashboardPage;
import com.automation.utils.AssertUtil;
import com.automation.utils.BrowserManager;
import com.automation.utils.ConfigManager;
import com.automation.utils.ScreenshotUtil;
import io.cucumber.java.en.*;

/**
 * Step definitions for Login feature
 */
public class LoginStepDefinitions {
    
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private ConfigManager config;
    
    public LoginStepDefinitions() {
        this.config = ConfigManager.getInstance();
        this.loginPage = new LoginPage();
        this.dashboardPage = new DashboardPage();
    }

    @Given("I am on the OrangeHRM login page")
    public void i_am_on_the_orange_hrm_login_page() {
        String baseUrl = config.getBaseUrl();
        System.out.println("Navigating to: " + baseUrl);
        loginPage.navigateTo(baseUrl);
        loginPage.waitForLoginPage();
        AssertUtil.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
        System.out.println("Successfully navigated to login page");
    }

    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() {
        String username = config.getAdminUsername();
        String password = config.getAdminPassword();
        System.out.println("Entering valid credentials - Username: " + username);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I enter invalid username {string} and password {string}")
    public void i_enter_invalid_username_and_password(String username, String password) {
        System.out.println("Entering invalid credentials - Username: " + username + ", Password: " + password);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I enter empty username and password")
    public void i_enter_empty_username_and_password() {
        System.out.println("Entering empty credentials");
        loginPage.enterUsername("");
        loginPage.enterPassword("");
    }

    @When("I enter empty username and valid password")
    public void i_enter_empty_username_and_valid_password() {
        String password = config.getAdminPassword();
        System.out.println("Entering empty username and valid password");
        loginPage.enterUsername("");
        loginPage.enterPassword(password);
    }

    @When("I enter valid username and empty password")
    public void i_enter_valid_username_and_empty_password() {
        String username = config.getAdminUsername();
        System.out.println("Entering valid username and empty password");
        loginPage.enterUsername(username);
        loginPage.enterPassword("");
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        System.out.println("Entering credentials - Username: " + username + ", Password: " + password);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I click on the login button")
    public void i_click_on_the_login_button() {
        System.out.println("Clicking login button");
        loginPage.clickLoginButton();
        
        // Add a small wait to allow page transition
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("I should be navigated to the dashboard page")
    public void i_should_be_navigated_to_the_dashboard_page() {
        dashboardPage.waitForDashboard();
        AssertUtil.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after login");
        System.out.println("Successfully logged in and dashboard is displayed");
    }

    @Then("I should see the dashboard title")
    public void i_should_see_the_dashboard_title() {
        AssertUtil.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard title should be visible");
        System.out.println("Dashboard title is visible");
    }

    @Then("the URL should contain {string}")
    public void the_url_should_contain(String expectedText) {
        String currentUrl = dashboardPage.getCurrentUrl();
        AssertUtil.assertContains(currentUrl, expectedText, "URL should contain " + expectedText);
        System.out.println("Current URL: " + currentUrl + " contains: " + expectedText);
    }

    @Then("I should see an error message")
    public void i_should_see_an_error_message() {
        AssertUtil.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid login");
        String errorMessage = loginPage.getErrorMessage();
        System.out.println("Error message displayed: " + errorMessage);
    }

    @Then("I should remain on the login page")
    public void i_should_remain_on_the_login_page() {
        AssertUtil.assertTrue(loginPage.isLoginPageDisplayed(), "Should remain on login page after invalid login");
        System.out.println("Remained on login page as expected");
    }

    @Then("I should see {string}")
    public void i_should_see(String result) {
        switch (result.toLowerCase()) {
            case "dashboard":
                dashboardPage.waitForDashboard();
                AssertUtil.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
                break;
            case "error_message":
                AssertUtil.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
                break;
            default:
                throw new IllegalArgumentException("Unknown result: " + result);
        }
        System.out.println("Expected result '" + result + "' verified successfully");
    }
}
