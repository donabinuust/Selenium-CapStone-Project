@register
Feature: User registration

Background:
	Given user is in the register page
	
@registerValid
Scenario Outline: user registers with valid credentials
When user enters "<name>" and "<company>" and "<email>" and "<password>"
Then user is taken to home page

Examples:
	|	name	|	company	|	email			|	password|	
	|	abc		|	abccomp	|	abc@gmail.com	|	abc@123	|
	|	def		|	defcomp	|	def@gmail.com	|	def@123	|
	|	ghi		|	ghicomp	|	ghi@gmail.com	|	ghi@123	|
	
@registerInvalid
Scenario Outline: user registers with invalid credentials
    When user enters "<name>" and "<company>" and "<email>" and "<password>"
    Then user sees an error message

Examples:
    | name | company | email        | password |
    |      | abccomp | abc@gmail.com| abc@123  |
    | xyz  |         | xyz@gmail.com| xyz@123  |
    | pqr  | pqrcomp | not-an-email | pqr@123  |
    | mno  | mnocomp | mno@gmail.com| short    |