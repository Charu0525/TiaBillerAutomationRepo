Feature: Configuration Functionality


  Scenario: Navigate to Referring Provider Management
    Given user navigates to login page
    When user enters username
    And user enters password
    And user clicks on login button
    When user opens menu bar and navigates to Referring Provider Management
    Then Referring Provider Management page should be displayed