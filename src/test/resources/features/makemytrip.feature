Feature: MakeMyTrip End to End Automation without Login
  As a user
  I want to validate MakeMyTrip core functionalities
  So that I can ensure application stability without login or payment
Background:
	Given user opens MakeMyTrip application
    Then login popup should be handled successfully
  #Home Page Module

  Scenario: Verify MakeMyTrip home page loads successfully
    Given user opens MakeMyTrip application
    Then MakeMyTrip home page should load successfully

  Scenario: Verify login popup is handled successfully
    Given user opens MakeMyTrip application
    Then login popup should be handled successfully

  Scenario: Verify presence of Flights, Hotels and Trains options
    Given user opens MakeMyTrip application
    Then Flights option should be visible
    And Hotels option should be visible
    And Trains option should be visible

  Scenario: Verify presence of From and To fields
    Given user opens MakeMyTrip application
    Then From field should be visible
    And To field should be visible

  Scenario: Verify presence of departure date picker
    Given user opens MakeMyTrip application
    Then departure date picker should be visible

  #Flights Search Module
 
  Scenario Outline: Search flights with valid From and To locations
    Given user is on Flights search page
    When user enters "<from>" and "<to>" locations
    And user selects valid departure date
    And user clicks on Search button
    Then flight search results should be displayed
    
    Examples:
	| from | to    |
	|NewDelhi|Hyderabad|

  Scenario Outline: Search flights with same source and destination
    Given user is on Flights search page
    When user enters "<from>" and "<to>" location
    Then appropriate validation message should be displayed
    
    Examples:
	| from | to    |
	|NewDelhi|NewDelhi|

  Scenario: Search flights without selecting travel date
    Given user is on Flights search page
    When user enters "<from>" and "<to>" locations
    And user clicks on Search button
    Then flight search results page should be displayed
    
    Examples:
	| from | to    |
	|Chennai |Hyderabad|

  Scenario: Verify flight search results page is displayed
    Given user has searched flights with valid details
    Then flight search results page should be displayed

  Scenario: Verify list of available flights is displayed
    Given user has searched flights with valid details
    Then list of available flights should be displayed

  #Trains Search Module

  Scenario: Navigate to trains search page
    Given user opens MakeMyTrip application
    When user navigates to Trains module
    Then trains search page should be displayed

  Scenario Outline: Search trains with valid From and To stations
    Given user is on Trains search page
    When user enters "<from>" and "<to>" stations
    And user selects travel date
    And user clicks on Search button
    Then train search results should be displayed
    
    Examples:
	| from | to    |
	|NewDelhi|Agra|

  Scenario Outline: Search trains without selecting travel date
    Given user is on Trains search page
    When user enters "<from>" and "<to>" stations
    And user clicks on train Search button
   	Then train search results should be displayed
    
    Examples:
	| from | to   |
	|Jaipur|Agra|
	|chennai|Mumbai|

  Scenario: Verify train search results page is displayed
    Given user is on Trains search page
    When user enters "Mumbai" and "Jaipur" stations
    And user selects travel date
    And user clicks on Search button
    Then train search results should be displayed

  #Hotels Search Module
 
  Scenario: Navigate to hotels search page
    Given user opens MakeMyTrip application
    When user navigates to Hotels module
    Then hotels search page should be displayed
 
  Scenario Outline: Search hotels with valid city and dates
    Given user is on Hotels search page
    When user enters "<city>" and selects check-in and check-out dates
    And user clicks on hotel Search button with selecting dates
    Then hotel search results should be displayed
    Examples:
    |  city  |
    | Mumbai |
 
  Scenario Outline: Search hotels without selecting dates
    Given user is on Hotels search page
    When user enters "<city>" and without selects check-in and check-out dates
    And user clicks on Search button without selecting dates
    Then hotel search results should be displayed
	Examples:
    |  city  |
    | Mumbai |
    |Chennai |
 
  Scenario Outline: Verify hotel search results page is displayed
    Given user has searched hotels with valid details
    Then hotel search results page should be displayed

  #Filters & Sorting Module

  Scenario: Apply price filter and verify results
    Given user is on search results page
    When user applies price filter
    Then filtered results should be displayed

  Scenario: Apply rating filter and verify results
    Given user is on search results page
    When user applies rating filter
    Then filtered results should be displayed based on rating

  Scenario: Sort search results by price
    Given user is on search results page
    When user sorts results by price
    Then results should be sorted by price correctly

  Scenario: Clear applied filters and verify results reset
    Given user has applied filters on search results
    When user clears all filters
    Then search results should be reset to default

  #Search Results Module

  Scenario: Click on a flight or hotel from search results
    Given user is on search results page
    When user clicks on a flight or hotel
    Then details page should be displayed

  Scenario: Verify details page is displayed
    Given user has clicked on a search result
    Then details page should be displayed successfully

  Scenario: Verify fare or price details are displayed
    Given user is on details page
    Then fare or price details should be visible

  #Navigation Module

  Scenario: Verify navigation between different modules works correctly
    Given user opens MakeMyTrip application
    When user navigates between Flights, Hotels and Trains modules
    Then navigation between modules should work correctly