import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class LoginSteps {

    WebDriver driver;


//    @Before
//    public void startBrowser(){
//
//
//    }


    // So in this step I'll just code everything in accordance with what should happen if the user
    // is still on the login page
    @Given("I am in the login page")
    public void i_am_in_the_login_page() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://ndosisimplifiedautomation.vercel.app/#practice");
        Thread.sleep(5000);

    }

    // So inside all these methods I'll have to write the Selenium code to interact with the
    // browser accordingly to what each step is defined to in the feature file
    @When("I enter a user email {string}")
    public void i_enter_a_user_email(String email) {
        driver.findElement(By.id("login-email")).sendKeys(email);
    }
    @And("I enter a password {string}")
    public void i_enter_a_password(String password) {

        driver.findElement(By.id("login-password")).sendKeys(password);
    }
    @And("I click the submit button")
    public void i_click_the_submit_button() {

        driver.findElement(By.id("login-submit")).click();
    }
    @Then("I should be successfully logged in")
    public void i_should_be_successfully_logged_in() throws InterruptedException {

        Thread.sleep(5000);
        Assert.assertTrue(driver.findElement(By.xpath( "//h2[starts-with(normalize-space(.), 'Welcome')]")).isDisplayed());
    }

    @Then("I should receive an error message {string}")
    public void I_should_receive_an_error_message(String message) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String fromAlert = alert.getText();
        alert.accept();
        Assert.assertEquals(fromAlert, message);

    }

    @After
    public  void closeBrowser(){

        if(driver !=null){
            driver.quit();
        }
    }
}
