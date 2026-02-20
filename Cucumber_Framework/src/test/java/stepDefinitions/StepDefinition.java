package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition {
public static	WebDriver driver;
String Expcted_Eid="";
String Actual_Eid="";
	
	@Given("i want to launch url {string} in abrowser")
	public void i_want_to_launch_url_in_abrowser(String url) {
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}

	@When("username as {string} and enter password as {string}")
	public void username_as_and_enter_password_as(String user, String pass) {
	   driver.findElement(By.name("txtUsername")).sendKeys(user);
	   driver.findElement(By.name("txtPassword")).sendKeys(pass);
	   
	}

	@When("i click loginbutton")
	public void i_click_loginbutton() throws Throwable {
	    driver.findElement(By.name("Submit")).click();
	    Thread.sleep(2000);
	}

	@Then("i validate url")
	public void i_validate_url() {
	    String Expcted="dashboard";
	    String Actual=driver.getCurrentUrl();
	    if(Actual.contains(Expcted)) {
	    	System.out.println("login sucess "+Expcted +""+Actual);
	    }else {
	    	System.out.println("login unsucess"+Expcted+" "+Actual);
	    }
	    
	    
	}

	@When("i close browser")
	public void i_close_browser() {
	    driver.close();
	}
	@When("i navigate to add employee page")
	public void i_navigate_to_add_employee_page() throws Throwable {
	  driver.findElement(By.xpath("//b[normalize-space()='PIM']")).click();
	  Thread.sleep(2000); 
	  driver.findElement(By.xpath("//input[@id='btnAdd']")).click();
	}

	@When("i enter firstname  as  {string}")
	public void i_enter_firstname_as(String fname) {
	   driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys(fname);
	}

	@When("i enter middle name as {string}")
	public void i_enter_middle_name_as(String mname) {
	 driver.findElement(By.xpath("//input[@id='middleName']")).sendKeys(mname);
	}

	@When("i enter last name as {string}")
	public void i_enter_last_name_as(String lname) {
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys(lname);
	   	}

	@When("i capture emp id value")
	public void i_capture_emp_id_value() {
Expcted_Eid	 =  driver.findElement(By.name("employeeId")).getAttribute("value");
	}

	@When("i click save button")
	public void i_click_save_button() throws Throwable {
	   driver.findElement(By.xpath("//input[@id='btnSave']")).click();
	   Thread.sleep(2000);
	}

	@When("i capture Employee id value")
	public void i_capture_employee_id_value() {
	Actual_Eid	=driver.findElement(By.xpath("//input[@id='personal_txtEmployeeId']")).getAttribute("value");
	if(Actual_Eid.equals(Expcted_Eid)) {
		Reporter.log("employee added sucessfully:"+Expcted_Eid+"  " +Actual_Eid,true);
		
	}else {
		
		Reporter.log("employee added unsucessfully:"+Expcted_Eid+"  " +Actual_Eid,true);
	    
	}



	}}
	