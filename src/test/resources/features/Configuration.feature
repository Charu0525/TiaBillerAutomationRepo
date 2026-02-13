Feature: Configuration Functionality-Referring Provider Management
  As a valid user
  I want to manage referring providers
  So that I can search, view, add and edit provider details

  Background:
    Given user is logged into TiaStat application
    And user logins with valid credentials
    When user opens menu bar and navigates to Referring Provider Management

  @Smoke @Regression
  Scenario: Verify Referring Provider Management page is displayed
    Then Referring Provider Management page should be displayed
    And Provider search fields should be visible
    And Add button should be enabled
    
  @Smoke
  Scenario: Search Referring Providers by Provider Name
    Then Referring Provider Management page should be displayed
    And Enter the provider details and click on search button
    Then user should be able to see the search results

