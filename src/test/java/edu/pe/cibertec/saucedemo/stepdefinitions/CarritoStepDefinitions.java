package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.questions.TheCart;
import edu.pe.cibertec.saucedemo.tasks.AddProductToCart;
import edu.pe.cibertec.saucedemo.tasks.RemoveProductFromCart;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.interactions.Click;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.equalTo;

public class CarritoStepDefinitions {

    @When("she adds the product {string} to the cart")
    public void sheAddsTheProductToTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddProductToCart.named(productName)
        );
    }

    @When("she removes the product {string} from the cart")
    public void sheRemovesTheProductFromTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RemoveProductFromCart.named(productName)
        );
    }

    @Then("the cart icon should display {string}")
    public void theCartIconShouldDisplay(String itemCount) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheCart.badgeCount(), equalTo(itemCount))
        );
    }

    @Then("the cart should contain {string} and {string}")
    public void theCartShouldContainAnd(String firstProduct, String secondProduct) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CarritoPage.CART_LINK)
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat(TheCart.items(), containsInAnyOrder(firstProduct, secondProduct))
        );
    }

    @Then("the cart should only contain {string}")
    public void theCartShouldOnlyContain(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CarritoPage.CART_LINK)
        );

        OnStage.theActorInTheSpotlight().should(
                seeThat(TheCart.items(), contains(productName))
        );
    }
}
