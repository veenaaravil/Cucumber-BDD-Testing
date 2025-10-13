package stepsDef;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class loginSteps {

    public WebDriver driver;
    public LoginPage loginpage;


    @Before
    public void setup(){
        driver = new ChromeDriver();
    }

    @After
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }

    @Given("I am on the OpenCart login page")
    public void i_am_on_the_open_cart_login_page() {
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        loginpage = new LoginPage(driver);
    }
    @Given("I have entered a valid username and password")
    public void i_have_entered_a_valid_username_and_password() throws InterruptedException {
        loginpage.enterEmail("qatestertest@gmail.com");
        loginpage.enterPassword("Test@123");
        Thread.sleep(1000);

    }
    @When("I click on the login button")
    public void i_click_on_the_login_button() throws InterruptedException {
        loginpage.clickLogin();
        Thread.sleep(1000);


    }
    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        System.out.println("Login passed");

    }


    @Given("I have entered a valid {string} and {string}")
    public void iHaveEnteredAValidAnd(String arg0, String arg1) {
    }

    @Given("I have entered a valid user and password")
    public void iHaveEnteredAValidUser(DataTable table) throws InterruptedException {

        List<Map<String,String>> maps = table.asMaps(String.class,String.class);

        for(Map<String,String> m: maps){
                loginpage.enterEmail(m.get("username"));
                loginpage.enterPassword(m.get("password"));
                Thread.sleep(9000);
                loginpage.clickLogin();

        }

    }

    @Given("I have entered a valid username and password as list")
    public void iHaveEnteredAValidUsernameAndPasswordAsList(DataTable table) throws InterruptedException {
        List<List<String>> lists = table.asLists();

        for (List<String> list : lists) {
            String email = list.get(0);
            String password = list.get(1);
            loginpage.enterEmail(email);
            loginpage.enterPassword(password);
            Thread.sleep(9000);
            loginpage.clickLogin();

        }
    }


//    @Given("I have entered invalid {string} and invalid {string}")
//    public void i_have_entered_invalid_and_invalid(String email, String pass) throws InterruptedException {
//        loginpage.enterEmail(email);
//        loginpage.enterPassword(pass);
//        Thread.sleep(1000);
//
//        loginpage.clickLogin();
//        Thread.sleep(1000);
//
//
//    }
//
//    @Then("I should see error indicating {string}")
//    public void i_should_see_error_indicating_warning_no_match_for_e_mail_address_and_or_password(String string) {
//        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
//    }
}
