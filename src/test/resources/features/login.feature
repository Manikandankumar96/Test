Feature: Orange HRM application

Scenario: Login should be success

Given User should navigate to the application
When User enters the username "Admin"
And User enters the password "admin123"
And User clicks on the Login button
Then User should be navigated to the Dashboard page


Scenario: Login should fail with invalid username and password

  Given User should navigate to the application
  When User enters the username "123"
  And User enters the password "456"
  And User clicks on the Login button
  Then User should see the error message "Invalid credentials"

