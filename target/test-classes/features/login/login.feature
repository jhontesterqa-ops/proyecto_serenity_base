Feature: Access to the application
  As a web user
  I want to access the home page
  To verify the site is online

  Scenario: Open browser successfully
    Given "John" wants to access the Web
    When he opens the home page
    Then he should see the tab title