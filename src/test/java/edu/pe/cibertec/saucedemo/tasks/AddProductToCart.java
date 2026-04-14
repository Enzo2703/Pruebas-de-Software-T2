package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class AddProductToCart implements Task {

    private final String product;

    public AddProductToCart(String product) {
        this.product = product;
    }

    public static AddProductToCart named(String product) {
        return Tasks.instrumented(AddProductToCart.class, product);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CarritoPage.addToCartButton(product))
        );
    }
}

