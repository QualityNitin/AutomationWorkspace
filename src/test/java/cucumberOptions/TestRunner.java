package cucumberOptions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions
(
		features="C:\\Users\\rajgu\\workspace3\\Automation\\src\\test\\java\\features",
		glue="stepDefinations", 
		stepNotifications = true,
		tags = "@RegTest",monochrome=true,
		plugin ={"pretty","junit:target\\cucumber.xml"}
)
		
public class TestRunner {

}
