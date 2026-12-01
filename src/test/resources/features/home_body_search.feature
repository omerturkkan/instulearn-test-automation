@US_003
Feature: Home page body search

  @ui
  Scenario: Visitor sees the welcome heading in the home body section
    Given the user is on the home page
    Then the home body heading should be "Transform Your Future with InstuLearn..."
