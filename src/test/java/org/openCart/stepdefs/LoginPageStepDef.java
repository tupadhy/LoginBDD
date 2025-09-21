package org.openCart.stepdefs;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openCart.pages.LoginPage;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginPageStepDef {

    private WebDriver driver;
    private LoginPage loginpage;


    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up the driver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I am on the OpenCart login page")
    public void i_am_on_open_cart_login_page(){

        driver.get("https://www.opencart.com/index.php?route=account/login");
        loginpage=new LoginPage(driver);
    }

    @Given("I have entered a valid username and password")
    public void i_have_entered_valid_username_and_password(){
        loginpage.EnterEmail("abc@gmail.com");
        loginpage.enterPassword("Password@12");
    }

    @When("I click on login button")
    public void i_click_on_login_button(){
        loginpage.clickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully(){
        System.out.println("You are on loginpages");
    }
}
