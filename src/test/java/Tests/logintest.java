package Tests;

import base.BaseClass;

import org.testng.Assert;
import org.testng.annotations.*;
import Pages.loginpage;

public class logintest extends BaseClass {

    @BeforeMethod
    public void init() {
        setup();
    }

    @Test
    public void loginTest() throws InterruptedException {
        loginpage login = new loginpage(driver);
        login.login("soundaryasonuu123", "paswrd123");
        String expected_url="https://adactinhotelapp.com/SearchHotel.php";
        Assert.assertEquals(driver.getCurrentUrl(),expected_url );
        Thread.sleep(2000);
        }

    @AfterMethod
    public void close() {
        tearDown();
    }
}