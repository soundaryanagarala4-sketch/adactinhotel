package Tests;

import base.BaseClass;
import org.testng.annotations.*;
import Pages.loginpage;
import Pages.searchhotel;

public class searchhoteltest extends BaseClass {

    @BeforeMethod
    public void init() {
        setup();
        new loginpage(driver).login("soundaryasonuu123", "paswrd123");
    }

    @Test
    public void searchHotelTest() {
        new searchhotel(driver).searchHotel();
    }

    @AfterMethod
    public void close() {
        tearDown();
    }
}