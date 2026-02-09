package cucumber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
/*
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "C:\\Users\\LENOVO\\eclipse-workspace\\APIFramework\\src\\test\\java\\Features",
    plugin ="json:target/jsonReports/cucumber-report.json",
    glue = "Stepdefinition"
   //tags = "@DeletePlace"
)
public class Testrunner {

}*/

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/java/Features",
    glue = "Stepdefinition",
    plugin = "json:target/jsonReports/cucumber-report.json"
    ,
    monochrome = true
    // tags = "@DeletePlace"
)


public class Testrunner {
}


