package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class VerifySummary implements Task {

    private final String itemTotal;

    public VerifySummary(String itemTotal) {
        this.itemTotal = itemTotal;
    }

    public static VerifySummary showsItemTotal(String itemTotal) {
        return Tasks.instrumented(VerifySummary.class, itemTotal);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Question<String> summaryText = Text.of(
                Target.the("item total")
                        .locatedBy(CheckoutPage.ITEM_TOTAL)
        );

        actor.should(
                seeThat(summaryText, containsString(itemTotal))
        );
    }
}
