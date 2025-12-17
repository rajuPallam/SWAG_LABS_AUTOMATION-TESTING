Feature: Swag labs
	Scenario Outline: swag labs login
		When open the browser
		And launch the swag labs site
		Then enter the"<username>"
		And Enter the"<password>"
		Then click the login button
		And addTo cart Product
		Then Remove the product
		Then Close the Browser
		Examples:
				|username				|	password		|
				|standard_user			|	secret_sauce	|
				|performance_glitch_user|	secret_sauce	|
				

		
		
