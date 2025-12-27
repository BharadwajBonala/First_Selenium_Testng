package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void validateLoginPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("admin@yourstore.com");
        loginPage.enterPassword("admin");
        loginPage.clickLogin();

    }
    @Test
    public void validateUserPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("admin@yourstore.com");
        loginPage.enterPassword("admin");
        loginPage.clickLogin();
    }




}
