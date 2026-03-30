package com.apiwebservice.config;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.restassured.RestAssured;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        dryRun = false,
        features = "src/test/resources/features/",
        glue = {"com.apiwebservice.stepdefs"},
        plugin = {"pretty", "html:target/cucumber-reports.html"}
)
public class RunCukesTest {

    @BeforeClass
    public static void setup() {
        RestAssured.useRelaxedHTTPSValidation();
    }
}