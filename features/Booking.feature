@booking
Feature: Book a flight

Background:
	Given user is in the home page
	
@viewFlights	
Scenario Outline: user views available flights
When user selects "<source>" and "<destination>"
Then list of available flights is displayed

Examples:
	|	source			|	destination		|
	|	Paris			|	Buenos Aires	|
	|	Philadelphia	|	Rome			|
	|	Portland		|	London			|	
	
@bookingValid
Scenario Outline: user books a flight using valid details
When user selects "<source>" and "<destination>"
And user chooses a flight
And user enters his "<name>" and "<address>" and "<city>" and "<state>" and "<zipcode>" and "<cardtype>" and "<cardno>" and "<month>" and "<year>" and "<nameoncard>"
Then booking is confirmed

Examples:
  | source       | destination | name          | address              | city        | state   | zipcode | cardtype | cardno           | month | year | nameoncard     |
  | Boston       | Berlin      | John Doe      | 123 Main Street      | Boston      | MA      | 02118   | Visa     | 4111111111111111 | 05    | 2026 | John Doe       |
  | San Diego    | New York    | Jane Smith    | 456 Ocean Avenue     | San Diego   | CA      | 92101   | American Express | 5555555555554444 | 08    | 2027 | Jane Smith     |
  | Mexico City  | Dublin      | Carlos Lopez  | 789 Reforma Blvd     | Mexico City | CDMX    | 01000   | Visa	| 378282246310005  | 11    | 2028 | Carlos Lopez   |
  
@bookingInvalid
Scenario Outline: user books a flight using invalid details
When user selects "<source>" and "<destination>"
And user chooses a flight
And user enters his "<name>" and "<address>" and "<city>" and "<state>" and "<zipcode>" and "<cardtype>" and "<cardno>" and "<month>" and "<year>" and "<nameoncard>"
Then system displays booking error message

Examples:
  | source       | destination | name          | address          | city        | state | zipcode | cardtype   | cardno         | month | year | nameoncard   |
  | Boston       | Berlin      |             | 123 Main Street  | Boston      | MA    | 02118   | Visa       | 4111111111111111 | 05    | 2026 | John Doe     |
  | San Diego    | New York    | Jane Smith    |                | San Diego   | CA    | 92101   | American Express | 5555555555554444 | 08    | 2027 | Jane Smith   |
  | Mexico City  | Dublin      | Carlos Lopez  | 789 Reforma Blvd | Mexico City | CDMX  | abcde   | American Express       | 378282246310005  | 11    | 2028 | Carlos Lopez |
  | Boston       | Berlin      | John Doe      | 123 Main Street  | Boston      | MA    | 02118   | Visa       | 123456          | 05    | 2026 | John Doe     |
  | San Diego    | New York    | Jane Smith    | 456 Ocean Ave    | San Diego   | CA    | 92101   | Visa | 5555555555554444 | 01    | 2020 | Jane Smith   |
  | Mexico City  | Dublin      | Carlos Lopez  | 789 Reforma Blvd | Mexico City | CDMX  | 01000   | Visa       | 378282246310005  | 13    | 2028 | Carlos Lopez |  