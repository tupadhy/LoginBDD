package runner;


import io.cucumber.junit.CucumberOptions;

@CucumberOptions(features="C:/Automation/Cucumber_Testing/src\\test\\resources\\features\\loginpage.feature",
        glue={"LoginPageStepDef.java"},
        plugin={"pretty", "html:target/cucumber-reports"},
        monochrome = true,
        publish=true
)

public class TestRunner {
}
