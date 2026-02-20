package testRunner;




import org.junit.runner.RunWith;

//import io.cucumber.junit.Cucumber;
//import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


//@RunWith(Cucumber.class)
@CucumberOptions(dryRun=false,features= {"./Featurefiles/adminlogin.feature"},
glue= {"stepDefinitions"},tags = ("@singledata or @multipledata"), monochrome = true,
plugin = {
        "pretty","html:target/cucumber-report.html",
        "json:target/cucumber-report.json",
        "junit:target/cucumber-report.xml"
        })
        public class Runner  extends AbstractTestNGCucumberTests{

}
