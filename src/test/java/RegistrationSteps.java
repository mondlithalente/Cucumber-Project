import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class RegistrationSteps {

    WebDriver driver;

    @Before
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Given("I am on the sign up page")
    public void i_am_on_the_sign_up_page() throws InterruptedException {
        driver.get("https://ndosisimplifiedautomation.vercel.app/#practice");
        Thread.sleep(2000);
    }

    @When("I click the sign up button")
    public  void i_click_the_sign_up_button(){
        driver.findElement(By.id("signup-toggle")).click();
    }
    @And("I enter my first name {string}")
    public void i_enter_my_first_name(String name) {
        driver.findElement(By.id("register-firstName")).sendKeys(name);
    }
    @And("I enter my last name {string}")
    public void i_enter_my_last_name(String surname) {

        driver.findElement(By.id("register-lastName")).sendKeys(surname);
    }
    @And("I provide a valid email address {string}")
    public void i_provide_a_valid_email_address(String address) {

        driver.findElement(By.id("register-email")).sendKeys(address);
    }
    @And("I create a strong password {string}")
    public void i_create_a_strong_password(String password) {

        driver.findElement(By.id("register-password")).sendKeys(password);
    }
    @And("I confirm the created password {string}")
    public void i_confirm_the_created_password(String confirmPassword) {

        driver.findElement(By.id("register-confirmPassword")).sendKeys(confirmPassword);
    }
    @And("I select a group that is not fully occupied {string}")
    public void i_select_a_group_that_is_not_fully_occupied(String group){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        WebElement selectGroup = driver.findElement(By.id("register-group"));
        wait.until(ExpectedConditions.elementToBeClickable(selectGroup));

        new Select(selectGroup).selectByVisibleText(group);
    }
    @And("I click the create account button")
    public void i_click_the_create_account_button() throws InterruptedException {

        driver.findElement(By.id("register-submit")).click();
        Thread.sleep(3000);
    }

    @Then("I should receive a successful registration message {string}")
    public void i_should_receive_a_successful_registration_message (String message){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String error = alert.getText();
        alert.accept();

        Assert.assertEquals(error, message);

    }

    @Then("I should receive an error {string}")
    public void i_should_receive_an_error(String errorMessage){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String error = alert.getText();
        alert.accept();

        Assert.assertEquals(error, errorMessage);

    }

    @After
    public  void closeBrowser(){

        if(driver !=null){
            driver.quit();
        }
    }

}
