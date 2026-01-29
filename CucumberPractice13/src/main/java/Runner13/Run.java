package Runner13;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"src/main/java/Feature13/ContactOfCustomers.Feature/"},glue ={"Stepdefinition13"},monochrome = true, tags = {"@Adhoc, @Function"})
public class Run {
	
	

}
