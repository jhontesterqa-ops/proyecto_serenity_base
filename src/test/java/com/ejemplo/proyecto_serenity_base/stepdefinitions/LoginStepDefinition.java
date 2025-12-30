package com.ejemplo.proyecto_serenity_base.stepdefinitions;

import com.ejemplo.proyecto_serenity_base.tasks.OpenBrowser;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class LoginStepDefinition {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    // Usamos {string} para capturar "John"
    @Given("{string} wants to access the Web")
    public void userWantsToAccessTheWeb(String actorName) {
        OnStage.theActorCalled(actorName).describedAs("Web User");
    }

    @When("he opens the home page")
    public void heOpensTheHomePage() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            OpenBrowser.onStartPage()
        );
    }

    @Then("he should see the tab title")
    public void heShouldSeeTheTabTitle() {
        // Validación pendiente
    }
    
}
