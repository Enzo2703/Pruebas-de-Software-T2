package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.questions.TheErrorMessage;
import edu.pe.cibertec.saucedemo.questions.ThePageTitle;
import edu.pe.cibertec.saucedemo.tasks.LoginAs;
import edu.pe.cibertec.saucedemo.tasks.OpenTheLoginPage;
import edu.pe.cibertec.saucedemo.tasks.VerificarSesion;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.interactions.Click;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class LoginStepDefinitions {

    private static final String LOGIN_TIME = "loginTime";

    @Given("{word} is on the SauceDemo login page")
    public void openLoginPage(String actorName) {
        Actor actor = OnStage.theActorCalled(actorName);
        actor.whoCan(BrowseTheWebWithPlaywright.usingTheDefaultConfiguration());
        actor.attemptsTo(OpenTheLoginPage.page());
    }

    @When("she logs in with username {string} and password {string}")
    public void loginWith(String username, String password) {
        long startTime = System.currentTimeMillis();

        OnStage.theActorInTheSpotlight().attemptsTo(
                LoginAs.user(username).withPassword(password)
        );

        long endTime = System.currentTimeMillis();
        OnStage.theActorInTheSpotlight().remember(LOGIN_TIME, endTime - startTime);
    }

    @When("she navigates to the cart page")
    public void sheNavigatesToTheCartPage() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CarritoPage.CART_LINK)
        );
    }

    @When("she navigates back to the inventory page")
    public void sheNavigatesBackToTheInventoryPage() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on("[data-test='continue-shopping']")
        );
    }

    @Then("she should be redirect to the inventory page")
    public void shouldBeRedirectedToInventoryPage() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ThePageTitle.displayed(), equalTo("Products"))
        );
    }

    @Then("she should see the page title {string}")
    public void shouldSeeThePageTitle(String pageTitle) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ThePageTitle.displayed(), equalTo(pageTitle))
        );
    }

    @Then("she should see the error message {string}")
    public void shouldSeeTheErrorMessage(String errorMessage) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheErrorMessage.displayed(), equalTo(errorMessage))
        );
    }

    @Then("the page load time should be greater than {int} milliseconds")
    public void thePageLoadTimeShouldBeGreaterThanMilliseconds(Integer expectedTime) {
        Long loginTime = OnStage.theActorInTheSpotlight().recall(LOGIN_TIME);

        assertThat("The login time was not greater than expected",
                loginTime,
                greaterThan(expectedTime.longValue()));
    }

    @Then("she should still be logged in")
    public void sheShouldStillBeLoggedIn() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarSesion.activa()
        );
    }

    @Then("she should remain on the login page")
    public void shouldRemainOnTheLoginPage() {

    }
}

