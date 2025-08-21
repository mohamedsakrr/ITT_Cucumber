package StepDefinition;

import Pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginStepDefinition {
    WebDriver driver ;
    LoginPage login ;


    @Given("user open Browser")
    public void user_open_browser() throws InterruptedException {
        // 2- New Object WebDriver
        driver = new ChromeDriver();

        // 4- New Object of Login page
        login = new LoginPage(driver);
    }

    @And("user navigate to login page")
    public void user_navigates() throws InterruptedException {
        driver.navigate().to("https://the-internet.herokuapp.com/login");
        Thread.sleep(500);

    }

    @When("user enter valid username and password")
    public void valid_date()
    {
        login.LoginSteps( "tomsmith","SuperSecretPassword!");

    }

    @And("user click on login BTN")
    public void login_button () throws InterruptedException {
        login.passwordPOM().sendKeys(Keys.ENTER);
        Thread.sleep(2000);
    }

    @Then("user could login successfully")
    public void success_login ()
    {
        String expectedResult = "You logged into a secure area!";
        String actualResult = driver.findElement(login.flashPOM()).getText();

        // Junit
        Assert.assertEquals(actualResult.contains(expectedResult),true);
        Assert.assertTrue(actualResult.contains(expectedResult));

    }

    @And("user go to home page")
    public void home_page ()
    {
    Assert.assertEquals("https://the-internet.herokuapp.com/secure",driver.getCurrentUrl());
    }

}
