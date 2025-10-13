Feature: Verify login page
  Background:
    Given I am on the OpenCart login page

  Scenario: Successful login with valid credentials
    Given I have entered a valid username and password as list
      |veena|1234|
      |vijay|3455|
    When I click on the login button
    Then I should be logged in successfully