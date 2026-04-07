package Tests;

import base.BaseClass;
import org.testng.annotations.*;
import Pages.*;

public class endtoendtest extends BaseClass {

    @BeforeMethod
    public void init() {
        setup();
    }

    @Test
    public void endToEndTest() {
        new loginpage(driver).login("soundaryasonuu123", "paswrd123");
        new searchhotel(driver).searchHotel();
        new selecthotel(driver).selectHotel();
        new bookhotel(driver).bookHotel();
    }

    @AfterMethod
    public void close() {
        tearDown();
    }
}