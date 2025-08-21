Feature: user should be able to login to the system


# Test Scenario: 1
  Scenario: user login with valid username and password
    Given user open Browser
    And user navigate to login page
    When user enter valid username and password
    And user click on login BTN
    Then user could login successfully
    And user go to home page




# Test Scenario: 2
  Scenario: user login with invalid username and password