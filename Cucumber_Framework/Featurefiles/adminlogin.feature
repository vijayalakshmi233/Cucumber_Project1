@tag
Feature:
login functionality
Background:
Given i want to launch url "http://orangehrm.qedgetech.com/" in abrowser
@singledata
Scenario:
validate admin login with valid username and password
When username as "Admin" and enter password as "Qedge123!@#"
And i click loginbutton
Then i validate url 
When i close browser
@multipledata
Scenario Outline:
validate login with multiple data
When username as "<username>" and enter password as "<password>"
And i click loginbutton
Then i validate url 
When i close browser
Examples:
|username|password|
|Admin|Qedge123!@#|
|Admin|qedge|
|Admin||
||Qedge123!@#|
|Admin|Qedge123!@#|
@addemp
Scenario Outline:
i want to add multiple emp
 When username as "Admin" and enter password as "Qedge123!@#"
And i click loginbutton
When i navigate to add employee page
When  i enter firstname  as  "<Firstname>"
When i enter middle name as "<Middlename>"
When  i enter last name as "<Lastname>"
When i capture emp id value
When  i click save button
When i capture Employee id value
When  i close browser
Examples:
|Firstname|Middlename|Lastname|
|Nampalli|vijaya|lakshmi1|
|Nampalli|vijaya|lakshmi2|
|Nampalli|vijaya|lakshmi3|
|Nampalli|vijaya|lakshmi4|
|Nampalli|vijaya|lakshmi5|


