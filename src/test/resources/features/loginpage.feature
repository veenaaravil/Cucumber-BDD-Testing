Feature: Verify login page
  Background:
    Given I am on the OpenCart login page

  Scenario: Successful login with valid credentials
    Given I have entered a valid user and password
        |username|password|
        |veena|1234|
        |vijay|3455|
    When I click on the login button
    Then I should be logged in successfully

#  Scenario Outline: Unsuccessful login with invalid credentials
#    Given I have entered invalid "<username>" and invalid "<password>"
#    When I click on the login button
#    Then I should see error indicating "<error-message>"
#
#    Examples:
#    | username | password | error-message |
#    | veena | 123 | Warning: No match for E-Mail Address and/or Password. |
#    | Keerthi | 124 | Warning: No match for E-Mail Address and/or Password. |

