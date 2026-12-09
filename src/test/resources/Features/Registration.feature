Feature: User Registration

  Scenario Outline: Successful Registration
    Given I am on the sign up page
    When I click the sign up button
    And I enter my first name "<firstname>"
    And I enter my last name "<lastname>"
    And I provide a valid email address "<email>"
    And I create a strong password "<password>"
    And I confirm the created password "<confirm_password>"
    And I select a group that is not fully occupied "<group>"
    And I click the create account button
    Then I should receive a successful registration message "<message>"

    Examples:
      | firstname         | lastname             | email                   | password  | confirm_password | group                         | message                                                                      |
      | testneverusedname | testneverusedsurname | testneveruseee@gmail.com | @12345678 | @12345678        | 0787 Testingmine Class (2027) | Registration submitted successfully. Your account is pending admin approval. |
      #| testtwoname | testtwosurname | testtwo@gmail.com | @12345678 | @12345678        | 0787 Testingmine Class (2027) ||

  Scenario Outline: Unsuccessful Registration
    Given I am on the sign up page
    When I click the sign up button
    And I enter my first name "<firstname>"
    And I enter my last name "<lastname>"
    And I provide a valid email address "<email>"
    And I create a strong password "<password>"
    And I confirm the created password "<confirm_password>"
    And I select a group that is not fully occupied "<group>"
    And I click the create account button
    Then I should receive an error "<message>"

    Examples:
      | firstname     | lastname         | email              | password  | confirm_password | group                         | message                             |
      | testonename   | testonesurname   | testone@gmail.com  | @12345678 | @12345678        | 0787 Testingmine Class (2027) | User with this email already exists |
      | testtwoname   | testtwosurname   | testtwo@gmail.com  | @12345678 | @1234567         | 0787 Testingmine Class (2027) | Passwords do not match!             |
      | testthreename | testthreesurname | testthreecom       | @12345678 | @12345678        | 0787 Testingmine Class (2027) | Please enter a valid email address  |
      | testfourename |                  | testfour@gmail.com | @12345678 | @12345678        | 0787 Testingmine Class (2027) | Please fill in all fields           |
      #| testfiveename | testfivesurname  | testfive@gmail.com | @12345678 | @12345678        | --Select Your Group--         | Please fill in all fields           |

