package edu.pe.cibertec.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

import edu.pe.cibertec.saucedemo.ui.ProductPage;

public class ClickOnProduct implements Task {

    private final String productName;

    public ClickOnProduct(String productName) {
        this.productName = productName;
    }

    public static ClickOnProduct named(String productName) {
        return Tasks.instrumented(ClickOnProduct.class, productName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target PRODUCT = Target.the("product")
                .locatedBy(ProductPage.productName(productName));

        actor.attemptsTo(
                Click.on(PRODUCT)
        );
    }
}
