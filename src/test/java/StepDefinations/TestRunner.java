package StepDefinations;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;



@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/Features/login.feature" ,
        glue={"StepDefinations"},
        tags="@smoketest",
        monochrome = true,
plugin ={

        "pretty",
        "html:target/cucumber-html-report",
        "json:target/JSONReports/report.json",
        "junit:target/JUNITReports/report.xml"

})


public class TestRunner {
/*
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/Features",
    glue = "StepDefinitions"
)
public class TestRunner {
}
*/

}








