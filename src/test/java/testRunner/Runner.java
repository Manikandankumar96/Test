package testRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		features = {"src/test/resources/features/scenarioOutline.feature"},
		dryRun = false,
		glue = "steps",
		plugin = {"pretty"},
		snippets = SnippetType.CAMELCASE,
		monochrome = true
		
		
		)



public class Runner extends AbstractTestNGCucumberTests {

}
