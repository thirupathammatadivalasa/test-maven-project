Feature: W3Schools test

  Scenario: Javascript page
    Given user launches Chrome browser
    When user opens W3Schools website
    And user clicks on javascipt link in menu
    Then search results for "Commonly Asked Questions" should be displayed in javascript
