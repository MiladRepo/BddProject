package stepDefs;

import io.cucumber.java.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class RegisterStepDefs {
    private static WebDriver driver;

    @After
    public static void after(){
        driver.quit();
    }

    @Given("I have started Chrome browser")
    public void iHaveStartedChromeBrowser() {
        driver = new ChromeDriver();
    }

    @Given("I have started Edge browser")
    public void iHaveStartedEdgeBrowser() {
        driver = new EdgeDriver();
    }
    
    @And("I am on {string}")
    public void i_am_on(String url) {
        driver.manage().window().maximize();
        driver.get(url);
    }

    @When("I add all the details {string} {string}")
    public void i_add_all_details(String lastname, String password2) throws InterruptedException {
        fillForm();
        sendKeys(By.name("Surname"), lastname);
        sendKeys(By.id("signupunlicenced_confirmpassword"), password2);
        click(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
        submit();
    }

    @When("I add details but not same password {string}")
    public void iAddDetailsButNotSamePassword(String password2) throws InterruptedException {
        fillForm();
        sendKeys(By.name("Surname"), "Hej");
        sendKeys(By.id("signupunlicenced_confirmpassword"), password2);
        click(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
        submit();
    }

    @When("I add details but dont check terms")
    public void iAddDetailsButDontCheckTerms() throws InterruptedException {
        fillForm();
        sendKeys(By.name("Surname"), "Hej");
        sendKeys(By.id("signupunlicenced_confirmpassword"), "123451234");
        submit();
    }

    @When("I add details without lastname {string}")
    public void iAddDetailsWithoutLastname(String lastname) throws InterruptedException {
        fillForm();
        sendKeys(By.name("Surname"), lastname);
        sendKeys(By.id("signupunlicenced_confirmpassword"), "123451234");
        click(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
        submit();
    }

    @Then("I should be registered")
    public void i_should_be_registered() {
        var actual = driver.findElement(By.cssSelector(".background-gray > h2")).getText();

        assertEquals("THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND", actual);
    }

    @Then("I should get an error message on password")
    public void iShouldGetAnErrorMessageOnPassword() {
        var actual = driver.findElement(By.cssSelector("span[for='signupunlicenced_confirmpassword']")).getText();

        assertEquals("Password did not match", actual);
    }

    @Then("I should get an error message on terms")
    public void iShouldGetAnErrorMessageOnTerms() {
        var actual = driver.findElement(By.cssSelector("span[for='AgreeToCodeOfEthicsAndConduct']")).getText();

        assertEquals("You must confirm that you have read, understood and agree to the Code of Ethics and Conduct", actual);
    }

    @Then("I should get an error message on lastname")
    public void iShouldGetAnErrorMessageOnLastname() {
        var actual = driver.findElement(By.cssSelector("span[for='member_lastname']")).getText();

        assertEquals("Last Name is required", actual);
    }

    private void fillForm(){
        sendKeys(By.className("custom-date"), "27/02/1992");
        sendKeys(By.name("Forename"), "Hej");
        sendKeys(By.name("EmailAddress"), "Hej@mail.se");
        sendKeys(By.name("ConfirmEmailAddress"), "Hej@mail.se");
        sendKeys(By.id("signupunlicenced_password"), "123451234");
        click(By.cssSelector("[for='signup_basketballrole_18']"));
        click(By.cssSelector("[for='sign_up_25']"));
        click(By.cssSelector("[for='sign_up_26']"));
    }
    private void submit() throws InterruptedException {
        driver.findElement(By.cssSelector("#fanmembersignup_agreetocodeofethicsandconduct")).submit();
        Thread.sleep(2000);
    }

    private void click(By by){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(by));
        driver.findElement(by).click();
    }

    private void sendKeys(By by, String keys){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(by));
        driver.findElement(by).sendKeys(keys);
    }
}
