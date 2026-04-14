package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class RemoveProductFromCart implements Task {

    private final String product;

    public RemoveProductFromCart(String product) {
        this.product = product;
    }

    public static RemoveProductFromCart named(String product) {
        return Tasks.instrumented(RemoveProductFromCart.class, product);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CarritoPage.removeButton(product))
        );
    }
}
