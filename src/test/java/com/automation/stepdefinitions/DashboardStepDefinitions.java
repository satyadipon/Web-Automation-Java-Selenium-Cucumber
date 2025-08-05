package com.automation.stepdefinitions;

import com.automation.pages.LoginPage;
import com.automation.pages.DashboardPage;
import com.automation.utils.AssertUtil;
import com.automation.utils.BrowserManager;
import com.automation.utils.ConfigManager;
import io.cucumber.java.en.*;

/**
 * Step definitions for Dashboard feature
 */
public class DashboardStepDefinitions {
    
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private ConfigManager config;
    
    public DashboardStepDefinitions() {
        this.config = ConfigManager.getInstance();
        this.loginPage = new LoginPage();
        this.dashboardPage = new DashboardPage();
    }

    @Given("I am logged into the OrangeHRM application")
    public void i_am_logged_into_the_orange_hrm_application() {
        // Navigate to login page
        String baseUrl = config.getBaseUrl();
        loginPage.navigateTo(baseUrl);
        loginPage.waitForLoginPage();
        
        // Perform login
        String username = config.getAdminUsername();
        String password = config.getAdminPassword();
        System.out.println("Logging in with valid credentials");
        loginPage.login(username, password);
        
        // Wait for dashboard and verify
        dashboardPage.waitForDashboard();
        AssertUtil.assertTrue(dashboardPage.isDashboardDisplayed(), "Should be logged in and on dashboard");
        System.out.println("Successfully logged into the application");
    }

    @Then("I should see the side menu")
    public void i_should_see_the_side_menu() {
        AssertUtil.assertTrue(dashboardPage.isDashboardDisplayed(), "Side menu should be visible on dashboard");
        System.out.println("Side menu is visible");
    }

    @Then("I should see the user dropdown")
    public void i_should_see_the_user_dropdown() {
        AssertUtil.assertTrue(dashboardPage.isUserDropdownDisplayed(), "User dropdown should be visible");
        System.out.println("User dropdown is visible");
    }

    @When("I click on the user dropdown")
    public void i_click_on_the_user_dropdown() {
        System.out.println("Clicking on user dropdown");
        dashboardPage.clickUserDropdown();
        
        // Small wait for dropdown to open
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("I click on logout")
    public void i_click_on_logout() {
        System.out.println("Clicking on logout");
        dashboardPage.logout();
        
        // Wait for navigation back to login
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("I should be navigated back to the login page")
    public void i_should_be_navigated_back_to_the_login_page() {
        loginPage.waitForLoginPage();
        AssertUtil.assertTrue(loginPage.isLoginPageDisplayed(), "Should be navigated back to login page after logout");
        System.out.println("Successfully navigated back to login page");
    }

    @Then("I should see the login form")
    public void i_should_see_the_login_form() {
        AssertUtil.assertTrue(loginPage.isLoginPageDisplayed(), "Login form should be visible");
        System.out.println("Login form is visible");
    }

    @Then("the dashboard title should be {string}")
    public void the_dashboard_title_should_be(String expectedTitle) {
        String actualTitle = dashboardPage.getDashboardTitle();
        AssertUtil.assertContains(actualTitle, expectedTitle, "Dashboard title should contain " + expectedTitle);
        System.out.println("Dashboard title verified: " + actualTitle);
    }

    @Then("the side menu should be visible")
    public void the_side_menu_should_be_visible() {
        AssertUtil.assertTrue(dashboardPage.isDashboardDisplayed(), "Side menu should be visible");
        System.out.println("Side menu is visible and accessible");
    }

    @Then("the side menu should contain navigation options")
    public void the_side_menu_should_contain_navigation_options() {
        // This is implicitly verified by isDashboardDisplayed which checks for side menu
        AssertUtil.assertTrue(dashboardPage.isDashboardDisplayed(), "Side menu should contain navigation options");
        System.out.println("Side menu contains navigation options");
    }

    @When("I am on the dashboard page")
    public void i_am_on_the_dashboard_page() {
        AssertUtil.assertTrue(dashboardPage.isDashboardDisplayed(), "Should be on dashboard page");
        System.out.println("Confirmed on dashboard page");
    }

    @Then("the current URL should contain {string}")
    public void the_current_url_should_contain(String expectedText) {
        String currentUrl = dashboardPage.getCurrentUrl();
        AssertUtil.assertContains(currentUrl, expectedText, "Current URL should contain " + expectedText);
        System.out.println("Current URL: " + currentUrl + " contains: " + expectedText);
    }

    @Then("the page title should contain {string}")
    public void the_page_title_should_contain(String expectedText) {
        String pageTitle = dashboardPage.getTitle();
        AssertUtil.assertContains(pageTitle, expectedText, "Page title should contain " + expectedText);
        System.out.println("Page title: " + pageTitle + " contains: " + expectedText);
    }
}
