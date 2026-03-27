package com.automation.demowebshop.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddProduct implements Task {

    public static final Target CATEGORY_BOOKS = Target.the("books category")
            .locatedBy("//a[contains(text(),'Books')]");

    public static final Target PRODUCT = Target.the("first product")
            .locatedBy("(//h2[@class='product-title']/a)[1]");

    public static final Target ADD_TO_CART = Target.the("add to cart button")
            .locatedBy("//input[@value='Add to cart']");

    public static AddProduct toCart() {
        return Tasks.instrumented(AddProduct.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(

                WaitUntil.the(CATEGORY_BOOKS, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CATEGORY_BOOKS),

                WaitUntil.the(PRODUCT, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(PRODUCT),

                WaitUntil.the(ADD_TO_CART, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ADD_TO_CART)
        );
    }
}