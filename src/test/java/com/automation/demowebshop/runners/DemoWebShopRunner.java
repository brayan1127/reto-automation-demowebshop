package com.automation.demowebshop.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "classpath:features",
        glue = "com.automation.demowebshop.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class DemoWebShopRunner {
}