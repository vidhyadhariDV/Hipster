Feature: End to End flow of booking
 Scenario: Successfully create a booking and complete partial payment through cash and complete payment through other mpde of payment
  Given the user is on the Login page
  When the user logs in with valid username and password
  When the user opens the Calendar module
  And creates a new booking for passengers
  And add first service for Passenger
  And add second service for Passenger
  And add first service for Passenger2
  Then the booking should be created successfully
  And proceeds to checkout
  And makes a partial payment using Cash
  And pays the remaining balance using another payment method
  Then the payment should be completed successfully
  Then a confirmation message should be displayed
