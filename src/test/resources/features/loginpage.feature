Feature: Login functionality for OpenCart E-commerce Website

As a user of OpenCart website
I want to login with my account
So that I can access my account-related features and manage my orders

Background:

Given I am on the OpenCart login page

  Scenario: Successful login with valid credentials
    Given I have entered a valid username and password
    When I click on login button
    Then I should be logged in successfully

    Scenario Outline: Unsuccessful login with invalid or empty credentials
      Given I have entered a invalid <username> and <password>
      When I click on login button
      Then I should see an error message indicating <error_message>

      Examples:
      |username             | password           | error_message                                        |
      |invalid@gmail.com    | invalidPassword    |Warning: No match for E-mail Address and/or Password. |
      |invalid2@gmail.com    | invalidPassword    |Warning: No match for E-mail Address and/or Password. |

      Scenario: Navigating to forgotten password page
        When I click on the "Forgotten Password" link
        Then I should be redirected to the password reset page
