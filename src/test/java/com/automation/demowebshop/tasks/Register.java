package com.automation.demowebshop.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;

public class Register implements Task {

    // BOTONES
    public static final Target REGISTER_BUTTON = Target.the("register button")
            .locatedBy("//a[@class='ico-register']");

    public static final Target GENDER_MALE = Target.the("gender male")
            .locatedBy("//input[@id='gender-male']");

    public static final Target REGISTER_SUBMIT = Target.the("register submit")
            .locatedBy("//input[@id='register-button']");

    public static final Target CONTINUE_BUTTON = Target.the("continue button")
            .locatedBy("//input[@value='Continue']");

    // CAMPOS
    public static final Target FIRST_NAME = Target.the("first name")
            .locatedBy("//input[@id='FirstName']");

    public static final Target LAST_NAME = Target.the("last name")
            .locatedBy("//input[@id='LastName']");

    public static final Target EMAIL = Target.the("email")
            .locatedBy("//input[@id='Email']");

    public static final Target PASSWORD = Target.the("password")
            .locatedBy("//input[@id='Password']");

    public static final Target CONFIRM_PASSWORD = Target.the("confirm password")
            .locatedBy("//input[@id='ConfirmPassword']");

    public static Register onThePage() {
        return Tasks.instrumented(Register.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String email = "test" + System.currentTimeMillis() + "@mail.com";

        actor.attemptsTo(
                Click.on(REGISTER_BUTTON),
                Click.on(GENDER_MALE),
                Enter.theValue("Juan").into(FIRST_NAME),
                Enter.theValue("Perez").into(LAST_NAME),
                Enter.theValue(email).into(EMAIL),
                Enter.theValue("Test1234").into(PASSWORD),
                Enter.theValue("Test1234").into(CONFIRM_PASSWORD),
                Click.on(REGISTER_SUBMIT),
                Click.on(CONTINUE_BUTTON) // 🔥 ESTE ES EL NUEVO
        );
    }
}