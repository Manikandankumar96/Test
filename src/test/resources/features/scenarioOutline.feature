

  Feature: Orange HRM Login

  Scenario Outline: Verify login with multiple credentials

  Given User should navigate to the application
  When User enters the username "<username>"
  And User enters the password "<password>"
  And User clicks on the Login button
  Then User should verify the login result "<result>"

  Examples:

  | username | password | result                  |
  | Admin    | admin123 | Dashboard               |
  | Admin    | test123  | Invalid credentials     |
  | test     | admin123 | Invalid credentials     |
  | test     | test123  | Invalid credentials     |

