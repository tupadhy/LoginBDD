package org.openCart.pages;


import com.google.common.collect.ImmutableMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.concurrent.TimeUnit;

public class LoginPage {

    private WebDriver driver;

    private  By emailInputLocator= By.name("email");
    private  By passwordInputLocator= By.name("password");
    private  By loginButtonLocator= By.xpath("//input[@type='submit']");
    private  By forgottenPaaswordLinkLocator= By.linkText("Forgot your password?");
    private By logoutButtonLocator = By.linkText("Logout");

    //Constructor
   public LoginPage(WebDriver driver){

       //System.getProperty("webdriver.chrome.driver", "C:\\Automation\\Cucumber_Testing\\src\\test\\resources\\drivers\\chromedriver.exe");
       //this.driver=driver;
       WebDriverManager.chromedriver().setup();  // Automatically sets the correct driver
       driver = new ChromeDriver();
       driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
       driver.manage().timeouts().pageLoadTimeout(40, TimeUnit.SECONDS);

   }

   //Methods
    public void EnterEmail(String email){
        WebElement emailInput= driver.findElement(emailInputLocator);
        emailInput.sendKeys(email);

    }

    public void enterPassword(String password){
       WebElement passwordInput= driver.findElement(passwordInputLocator);
       passwordInput.sendKeys(password);
    }

    public void clickLoginButton(){
       WebElement loginButton= driver.findElement(loginButtonLocator);
       loginButton.click();
    }




}
