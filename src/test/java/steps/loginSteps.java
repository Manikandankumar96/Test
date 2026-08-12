package steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginSteps {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@Given("User should navigate to the application")
	public void userShouldNavigate() {
		driver = new ChromeDriver();
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	
	@When("User enters the username {string}")
	public void userEntersUsername(String username) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']"))).sendKeys(username);
		
	}
	
	@When("User enters the password {string}")
	public void userEntersPassword(String password) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']"))).sendKeys(password);
		
	}
	
	@When("User clicks on the Login button")
	public void userClicksOnTheLoginButton() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}
	
	@Then("User should be navigated to the Dashboard page")
	public void userShouldBeNavigatedToTheDashboardPage() {	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='client brand banner']")));
	boolean text = driver.findElement(By.xpath("//img[@alt='client brand banner']")).isDisplayed();
	Assert.assertTrue(text, "Dashboard page is not displayed");
	driver.close();
	}
	
	@Then("User should see the error message {string}")
	public void UserShouldSeeTheErrorMessageInvalidCredentials(String expectedMessage) {
		String actualMessage = wait.until(
	    ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(@class,'oxd-alert-content-text')]")))
	            .getText();

	    Assert.assertEquals(actualMessage, expectedMessage);

	     }
	
	
	 @Then("User should verify the login result {string}")
	 public void userShouldVerifyTheLoginResult(String result) {
     driver.quit();

	   }
	

}
