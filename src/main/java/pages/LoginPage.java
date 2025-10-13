package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v85.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    public WebDriver driver;

    @FindBy(id = "email") public WebElement username;
    @FindBy(id = "pass") public WebElement password;
    @FindBy(xpath = "//button[@name='login']") public WebElement loginBtn;

    public LoginPage(WebDriver driver){
        PageFactory.initElements(driver,this);

    }

    public void enterEmail(String email){
        username.sendKeys(email);
    }
    public void enterPassword(String pass){
        password.sendKeys(pass);
    }
    public void clickLogin(){
        loginBtn.click();
    }

}
