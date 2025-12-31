package stepDefinations;


import java.util.List;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinations {
	
	@Given("^User is on Netbanking landing page$")
    public void user_is_on_netbanking_landing_page() throws Throwable {
		System.out.println("Landed on Netbanking Landing page");
    }

	@When("^User login into application with \"([^\"]*)\" and password \"([^\"]*)\"$")
    public void user_login_into_application_with_something_and_password_something(String strArg1, String strArg2) throws Throwable {
			
		System.out.println(strArg1);
		System.out.println(strArg2);
	
	}

    @Then("^Home page is populated$")
    public void home_page_is_populated() throws Throwable {
    	System.out.println("Home Page Pop up appeared");
    }

    @And("^Cards displayed are \"([^\"]*)\"$")
    public void cards_displayed_are_something(String strArg1) throws Throwable {
    	System.out.println(strArg1);
    
    }
    

    @When("^Sign up with following details$")
    public void sign_up_with_following_details(DataTable data) throws Throwable {
    	
    	/*List<String> obj = data.asList();
    	System.out.println(obj);*/
    }
    
    @When("^User login in to application with (.+) and password (.+)$")
    public void user_login_in_to_application_with_and_password(String username, String password) throws Throwable 
    {
    	System.out.println(username);
    	System.out.println(password);
    }
    
    @When("^Background is me$")
    public void background_is_me() throws Throwable {
    	System.out.println("I am background");
    }
}
