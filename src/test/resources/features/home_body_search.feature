@US_003
Feature: Home page body search

  @ui
  Scenario: Visitor sees the welcome heading in the home body section
    Given the user is on the home page
    Then the home body heading should be "Transform Your Future with InstuLearn..."
  
  @ui
  Scenario: Visitor searches from the home body section
    Given the user is on the home page
    When the user searches for "java" in the home body section
    Then the page URL should contain "/search?search=java"
