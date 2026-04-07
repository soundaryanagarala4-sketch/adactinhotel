package Tests;

import base.BaseClass;
import org.testng.annotations.*;
import Pages.*;

public class selecthoteltest extends BaseClass {

    @BeforeMethod
    public void init() {
        setup();
        new loginpage(driver).login("soundaryasonuu123", "paswrd123");
        new searchhotel(driver).searchHotel();
    }

    @Test
    public void selectHotelTest() {
        new selecthotel(driver).selectHotel();
    }

    @AfterMethod
    public void close() {
        tearDown();
    }
}