package StepDefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleSearchSteps {
    @Given("browser is open")
    public void browser_is_open() {
        // Write code here that turns the phrase above into concrete actions
       // throw new io.cucumber.java.PendingException();
        System.out.println("Inside Step-broswer is open");
    }
    @And("user is on google search page")
    public void user_is_on_google_search_page() {
        // Write code here that turns the phrase above into concrete actions
      //  throw new io.cucumber.java.PendingException();
        System.out.println("Inside Step-User is on google search page");
    }
    @When("user enters a text in search box")
    public void user_enters_a_text_in_search_box() {
        // Write code here that turns the phrase above into concrete actions
     //   throw new io.cucumber.java.PendingException();
        System.out.println("Inside Step-User enters a text in search box");
    }
    @And("hits enter")
    public void hits_enter() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("Inside Step-hits enter");
    }
    @Then("user is navigated to search results")
    public void user_is_navigated_to_search_results() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("Inside Step-user is navigated to search results");
    }
}
