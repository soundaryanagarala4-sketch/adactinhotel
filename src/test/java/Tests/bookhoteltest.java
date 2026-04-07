package Tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.bookhotel;
import Pages.loginpage;
import Pages.searchhotel;
import Pages.selecthotel;
import base.BaseClass;

public class bookhoteltest extends BaseClass {

    @BeforeMethod
    public void init() {
        setup();
        new loginpage(driver).login("soundaryasonuu123", "paswrd123");
        new searchhotel(driver).searchHotel();
        new selecthotel(driver).selectHotel();
    }

    @Test
    public void bookHotelTest() {
        new bookhotel(driver).bookHotel();
    }

    @AfterMethod
    public void close() {
        tearDown();
    }
}