package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DashboardTest {

    @Given("an example scenario")
    public void an_example_scenario() {
        System.out.println("its Given");
    }

    @When("all the step defination are implimented")
    public void all_the_step_defination_are_implimented() {
        System.out.println("its When");
    }

    @Then("the scenario passed")
    public void the_scenario_passed() {
        System.out.println("its Then");
    }
}
