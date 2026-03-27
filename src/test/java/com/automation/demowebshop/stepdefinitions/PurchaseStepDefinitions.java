package com.automation.demowebshop.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;
import io.github.bonigarcia.wdm.WebDriverManager;
import com.automation.demowebshop.tasks.Register;
import com.automation.demowebshop.tasks.AddProduct;
import com.automation.demowebshop.tasks.Checkout;

public class PurchaseStepDefinitions {

    @Given("that the user is on the Demo Web Shop page")
    public void openPage() {
        WebDriverManager.chromedriver().setup();

        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("User").wasAbleTo(
                Open.url("https://demowebshop.tricentis.com/")
        );
    }

    @When("the user registers with valid data")
    public void registerUser() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Register.onThePage()
        );
    }

    @And("logs into the application")
    public void login() {
        System.out.println("Login pendiente...");
    }

    @And("selects a product category")
    public void selectCategory() {
        System.out.println("Selección de categoría pendiente...");
    }

    @And("adds a product to the shopping cart")
    public void addProduct() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddProduct.toCart()
        );
    }

    @And("proceeds to checkout")
    public void checkout() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Checkout.process()
        );
    }

    @And("enters shipping information")
    public void shipping() {
        System.out.println("Envío pendiente...");
    }

    @And("selects credit card as payment method")
    public void payment() {
        System.out.println("Pago pendiente...");
    }

    @And("confirms the order")
    public void confirmOrder() {
        System.out.println("Confirmación pendiente...");
    }

    @Then("the user should see the confirmation message {string}")
    public void validateMessage(String message) {
        System.out.println("Validación pendiente: " + message);
    }
}