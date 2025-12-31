Feature: Application Login

Background:
Given User is on Netbanking landing page
When Background is me
Then Home page is populated

@SmokeTest @RegTest
Scenario: Home page defaults login
Given User is on Netbanking landing page
When User login into application with "Nitin" and password "1234"
Then Home page is populated
And Cards displayed are "true"

@MobileTest @RegTest
Scenario: Home page defaults login
Given User is on Netbanking landing page
When User login into application with "shweta" and password "5678"
Then Home page is populated
And Cards displayed are "false"

@SanityTest
Scenario: Home page defaults login
Given User is on Netbanking landing page
When Sign up with following details
|MyName | MyPass |MyEmail | MyReEmail |MyContanct|
Then Home page is populated
And Cards displayed are "false"

@SanityTest
Scenario Outline: Home page defaults login
Given User is on Netbanking landing page
When User login in to application with <Username> and password <Password>
Then Home page is populated
And Cards displayed are "false"

Examples:
|Username |Password |
|Nitin		|1111			|
|Archu		|1234			|
|Savita		|1234			|
|Vinayak	|1234			|
|Riya			|1234			|
