package edu.pe.cibertec.saucedemo.questions;

import edu.pe.cibertec.saucedemo.ui.ProductDetailPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.questions.Text;
import net.serenitybdd.screenplay.playwright.questions.Visibility;

public class TheProductDetail {

    public static Question<String> name() {
        return actor -> Text.of(
                Target.the("product name")
                        .locatedBy(ProductDetailPage.PRODUCT_NAME)
        ).answeredBy(actor);
    }

    public static Question<String> price() {
        return actor -> Text.of(
                Target.the("product price")
                        .locatedBy(ProductDetailPage.PRODUCT_PRICE)
        ).answeredBy(actor);
    }

    public static Question<Boolean> addToCartButtonIsVisible() {
        return actor -> Visibility.of(
                Target.the("add to cart button")
                        .locatedBy(ProductDetailPage.ADD_TO_CART_BUTTON)
        ).answeredBy(actor);
    }
}
