Feature: Dashboard Functionality
  As a logged-in user of the OrangeHRM system
  I want to be able to interact with the dashboard
  So that I can navigate through the application

  Background:
    Given I am logged into the OrangeHRM application

  @smoke @positive
  Scenario: Verify dashboard elements are displayed
    Then I should see the dashboard title
    And I should see the side menu
    And I should see the user dropdown

  @regression @positive
  Scenario: User can logout from dashboard
    When I click on the user dropdown
    And I click on logout
    Then I should be navigated back to the login page
    And I should see the login form

  @regression @positive
  Scenario: Verify dashboard title
    Then the dashboard title should be "Dashboard"

  @regression @positive
  Scenario: Verify side menu is accessible
    Then the side menu should be visible
    And the side menu should contain navigation options

  @smoke @positive
  Scenario: Verify user can navigate within dashboard
    When I am on the dashboard page
    Then the current URL should contain "dashboard"
    And the page title should contain "OrangeHRM"
