package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;
    private By usernameTextBox = By.id("Email");
    private By passwordTextBox = By.id("Password");
    private By loginButton = By.xpath("//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/form/div[3]/button");

    public LoginPage(WebDriver driver){
         this.driver= driver;
    }

    public void enterEmail(String username){

        driver.findElement(usernameTextBox).clear();
        driver.findElement(usernameTextBox).sendKeys(username);
    }

    public void enterPassword(String pswd){
        driver.findElement(passwordTextBox).clear();
        driver.findElement(passwordTextBox).sendKeys(pswd);
    }

    public void clickLogin(){
        driver.findElement(loginButton).click();
       System.out.println("title is :" +driver.getTitle());
    }
}
