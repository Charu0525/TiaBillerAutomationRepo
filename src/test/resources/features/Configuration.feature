Feature: Configuration Functionality


  Scenario: Navigate to Referring Provider Management
    Given user logins with valid credentials
    When user opens menu bar and navigates to Referring Provider Management
    Then Referring Provider Management page should be displayed
    And Enter the provider details and click on search button
    Then user should be able to see the search results
