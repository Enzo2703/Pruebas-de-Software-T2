package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.CompleteCheckout;
import edu.pe.cibertec.saucedemo.tasks.VerifySummary;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.questions.Text;
import net.serenitybdd.screenplay.playwright.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class CheckoutStepDefinitions {

    @And("she proceeds to checkout with first name {string}, last name {string} and postal code {string}")
    public void sheProceedsToCheckoutWithFirstNameLastNameAndPostalCode(String firstName, String lastName, String postalCode) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompleteCheckout.withData(firstName, lastName, postalCode)
        );
    }

    @And("she verifies the order summary shows item total {string}")
    public void sheVerifiesTheOrderSummaryShowsItemTotal(String itemTotal) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerifySummary.showsItemTotal(itemTotal)
        );
    }

    @And("she completes the order")
    public void sheCompletesTheOrder() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CheckoutPage.FINISH_BUTTON)
        );
    }

    @Then("she should see the confirmation message {string}")
    public void sheShouldSeeTheConfirmationMessage(String confirmationMessage) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Text.of(
                                Target.the("confirmation message")
                                        .locatedBy(CheckoutPage.CONFIRMATION_MESSAGE)
                        ),
                        equalTo(confirmationMessage)
                )
        );
    }

    @Then("the checkout form should remain visible")
    public void theCheckoutFormShouldRemainVisible() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        Visibility.of(
                                Target.the("first name field")
                                        .locatedBy(CheckoutPage.FIRST_NAME_FIELD)
                        ),
                        is(true)
                )
        );
    }
}
