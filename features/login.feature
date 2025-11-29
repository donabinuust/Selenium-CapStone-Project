@login
Feature: Login to the website

Background:
	Given user is in the login page
	
@loginValid
Scenario Outline: user logs in with valid credentials
When user enters "<email>" and "<password>"
Then user is taken to home page

Examples:
	|	email			|	password	|
	|	abc@gmail.com	|	abc@123		|
	|	def@gmail.com	|	def@123		|
	|	ghi@gmail.com	|	ghi@123		|
	
@loginInvalid
Scenario Outline: user logs in with invalid credentials
When user enters "<email>" and "<password>"
Then user sees an error message

Examples:
	|	email			|	password	|
	|	abc@gmail.com	|				|
	|					|	def@123		|
	|	ghigmail.com	|	ghi@123		|
	|	ghi@g			|	ghi@123		|