package Tests;

import base.BaseClass;

import org.testng.Assert;
import org.testng.annotations.*;
import Pages.loginpage;

public class loginwithmultipleusers extends BaseClass {

    @DataProvider(name = "users")
    public Object[][] getUsers() {
        return new Object[][] {
            {"user1", "pass1"},
            {"user2", "pass2"},
            {"soundaryasonuu123", "paswrd123"}
        };
        		
    }

    @BeforeMethod
    public void init() {
        setup();
    }

    @Test(dataProvider = "users")
    public void loginMultipleUsers(String username, String password) {
        new loginpage(driver).login(username, password);
        String expected_url="https://adactinhotelapp.com/SearchHotel.php";
        Assert.assertEquals(driver.getCurrentUrl(),expected_url );
    }

    @AfterMethod
    public void close() {
        tearDown();
    }
}
