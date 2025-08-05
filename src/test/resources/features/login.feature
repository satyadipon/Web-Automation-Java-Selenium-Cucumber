Feature: Login Functionality
  As a user of the OrangeHRM system
  I want to be able to login with valid credentials
  So that I can access the application dashboard

  Background:
    Given I am on the OrangeHRM login page

  @smoke @positive
  Scenario: Successful login with valid credentials
    When I enter valid username and password
    And I click on the login button
    Then I should be navigated to the dashboard page
    And I should see the dashboard title
    And the URL should contain "dashboard"

  @regression @negative
  Scenario: Failed login with invalid credentials
    When I enter invalid username "InvalidUser" and password "InvalidPassword"
    And I click on the login button
    Then I should see an error message
    And I should remain on the login page

  @regression @negative
  Scenario: Failed login with empty credentials
    When I enter empty username and password
    And I click on the login button
    Then I should see an error message
    And I should remain on the login page

  @regression @negative
  Scenario: Failed login with empty username
    When I enter empty username and valid password
    And I click on the login button
    Then I should see an error message
    And I should remain on the login page

  @regression @negative  
  Scenario: Failed login with empty password
    When I enter valid username and empty password
    And I click on the login button
    Then I should see an error message
    And I should remain on the login page

  @regression @boundary
  Scenario Outline: Login with different credentials
    When I enter username "<username>" and password "<password>"
    And I click on the login button
    Then I should see "<result>"

    Examples:
      | username | password    | result           |
      | Admin    | admin123    | dashboard        |
      | admin    | admin123    | error_message    |
      | Admin    | Admin123    | error_message    |
      | test     | test123     | error_message    |
