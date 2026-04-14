package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.ProductPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.selectactions.SelectByVisibleTextFromTarget;

public class SortProducts implements Task {

    private final String option;

    public SortProducts(String option) {
        this.option = option;
    }

    public static SortProducts by(String option) {
        return Tasks.instrumented(SortProducts.class, option);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target dropdown = Target.the("sort dropdown")
                .locatedBy(ProductPage.SORT_DROPDOWN);

        actor.attemptsTo(
                new SelectByVisibleTextFromTarget(dropdown, option)
        );
    }
}
