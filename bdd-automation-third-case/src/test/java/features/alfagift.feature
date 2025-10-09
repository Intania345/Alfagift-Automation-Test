Feature: Verify the app works

  Scenario: Login with unregistered account
    Given Launch the app and go to login page
    When  Login with unregistered account
    Then  Get error validation
