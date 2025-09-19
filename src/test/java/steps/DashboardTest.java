package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DashboardTest {
    public WebDriver driver;
    @Given("the user has to be in the login page")
    public void the_user_has_to_be_in_the_login_page() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://nightly.skillzen.ai/login");
        Thread.sleep(1000);
    }
    @When("the user enters email in email text field")
    public void the_user_enters_email_in_email_text_field() throws InterruptedException {
        WebElement emailId = driver.findElement(By.xpath("//input[@name='email']"));
        emailId.sendKeys("nageshkumar.k@skill-mine.com");
        Thread.sleep(1000);


    }
    @When("the user enters password in password field")
    public void the_user_enters_password_in_password_field() throws InterruptedException {
        WebElement emailId = driver.findElement(By.xpath("//input[@name='password']"));
        emailId.sendKeys("Test@123");
        Thread.sleep(1000);
    }
    @When("the user click on login button")
    public void the_user_click_on_login_button() throws InterruptedException {
        WebElement loginButton = driver.findElement(By.xpath("//button[.='Sign In']"));
        loginButton.click();
        Thread.sleep(1000);

    }
    @Then("the the user should be successfully in to the application")
    public void the_the_user_should_be_successfully_in_to_the_application() throws InterruptedException {
        String actualTitle = driver.getTitle();
        String expectedLoginPageTitle = "Skillzen Admin - Learning Management System";
        if(actualTitle.equals(expectedLoginPageTitle)) {
            System.out.println("Testcases passed: User is successfully LoggedIn verified upon its title");
        }
        else {
            System.out.println("Testcases failed: Title did not matched or invalid username or password");
        }
        Thread.sleep(1000);
        driver.quit();

    }
}
