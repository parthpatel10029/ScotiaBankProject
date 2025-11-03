package com.fdmgroup.stepdefinition;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Features",
    glue = "com/fdmgroup/stepdefinition",
    tags ="@BookAppointment",
    plugin = {"pretty", "html:src/test/resources/reports/cucumber-report.html"},
    monochrome = true,
    publish = true
)
public class TestRunner {}
