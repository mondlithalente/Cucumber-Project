Feature: User Login

  # Then here in this file with "<email>" im telling my scenario that I am going to be getting
  # the email field from somewhere either an excel file, config, or something else

  # So these are still my positive tests
  Scenario Outline: Successful User Login
    Given I am in the login page
    When I enter a user email "<email>"
    And I enter a password "<password>"
    And I click the submit button
    Then I should be successfully logged in

    Examples:
      | email              | password  |
      | playtest@gmail.com | 1234567!  |
      | admin@gmail.com    | @12345678 |

  # And these are negative tests
  Scenario Outline: Unsuccessful login
    Given I am in the login page
    When I enter a user email "<email>"
    And I enter a password "<password>"
    And I click the submit button
    Then I should receive an error message "<message>"

    Examples:
      | email              | password   | message                              |
      | playtest@gmail.com | 123456789! | Invalid email or password            |
      | admin@gmail.com    |            | Please enter both email and password |
