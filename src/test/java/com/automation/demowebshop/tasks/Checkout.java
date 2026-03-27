package com.automation.demowebshop.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Checkout implements Task {

    // CARRITO
    public static final Target SHOPPING_CART = Target.the("shopping cart")
            .locatedBy("//span[@class='cart-label']");

    public static final Target TERMS = Target.the("terms checkbox")
            .locatedBy("//input[@id='termsofservice']");

    public static final Target CHECKOUT_BUTTON = Target.the("checkout button")
            .locatedBy("//button[@id='checkout']");

    // FORMULARIO
    public static final Target COUNTRY = Target.the("country")
            .locatedBy("//select[@id='BillingNewAddress_CountryId']");

    public static final Target CITY = Target.the("city")
            .locatedBy("//input[@id='BillingNewAddress_City']");

    public static final Target ADDRESS = Target.the("address")
            .locatedBy("//input[@id='BillingNewAddress_Address1']");

    public static final Target ZIP = Target.the("zip")
            .locatedBy("//input[@id='BillingNewAddress_ZipPostalCode']");

    public static final Target PHONE = Target.the("phone")
            .locatedBy("//input[@id='BillingNewAddress_PhoneNumber']");

    // BOTONES CONTINUE POR PASO
    public static final Target CONTINUE_BILLING = Target.the("continue billing")
            .locatedBy("//input[@onclick='Billing.save()']");

    public static final Target CONTINUE_SHIPPING = Target.the("continue shipping")
            .locatedBy("//input[@onclick='Shipping.save()']");

    public static final Target CONTINUE_METHOD = Target.the("continue shipping method")
            .locatedBy("//input[@onclick='ShippingMethod.save()']");

    public static final Target CONTINUE_PAYMENT = Target.the("continue payment")
            .locatedBy("//input[@onclick='PaymentMethod.save()']");

    public static final Target CONTINUE_PAYMENT_INFO = Target.the("continue payment info")
            .locatedBy("//input[@onclick='PaymentInfo.save()']");

    public static final Target CONFIRM_BUTTON = Target.the("confirm order")
            .locatedBy("//input[@value='Confirm']");

    public static final Target SUCCESS_MESSAGE = Target.the("order success")
            .locatedBy("//div[@class='title']/strong");

    public static Checkout process() {
        return Tasks.instrumented(Checkout.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                // IR AL CARRITO
                WaitUntil.the(SHOPPING_CART, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(SHOPPING_CART),

                WaitUntil.the(TERMS, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(TERMS),

                Click.on(CHECKOUT_BUTTON),

                // LLENAR FORMULARIO
                WaitUntil.the(COUNTRY, isVisible()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byVisibleText("United States").from(COUNTRY),
                Enter.theValue("Bogota").into(CITY),
                Enter.theValue("Calle 123").into(ADDRESS),
                Enter.theValue("110111").into(ZIP),
                Enter.theValue("3001234567").into(PHONE),

                // FACTURACION
                WaitUntil.the(CONTINUE_BILLING, isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(CONTINUE_BILLING),
                Click.on(CONTINUE_BILLING),

                // METODO
                WaitUntil.the(CONTINUE_SHIPPING, isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(CONTINUE_SHIPPING),
                Click.on(CONTINUE_SHIPPING),

                // ENVIO
                WaitUntil.the(CONTINUE_METHOD, isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(CONTINUE_METHOD),
                Click.on(CONTINUE_METHOD),

                // METODO DE PAGO
                WaitUntil.the(CONTINUE_PAYMENT, isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(CONTINUE_PAYMENT),
                Click.on(CONTINUE_PAYMENT),

                // INFO DE PAGO
                WaitUntil.the(CONTINUE_PAYMENT_INFO, isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(CONTINUE_PAYMENT_INFO),
                Click.on(CONTINUE_PAYMENT_INFO),

                // CONFIRMAR ORDEN
                WaitUntil.the(CONFIRM_BUTTON, isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(CONFIRM_BUTTON),
                Click.on(CONFIRM_BUTTON),

                // VALIDACIÓN FINAL
                WaitUntil.the(SUCCESS_MESSAGE, isVisible()).forNoMoreThan(10).seconds()
        );
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}