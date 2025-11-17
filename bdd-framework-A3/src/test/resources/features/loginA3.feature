Feature: Login functionality

  Scenario: Valid Login
    Given user is on the login page
    When users enter valid username and password
    And clicks on the login button
    Then user should be redirected to the homepage