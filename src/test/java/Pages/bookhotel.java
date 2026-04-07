package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class bookhotel {
    WebDriver driver;

    By firstName = By.id("first_name");
    By lastName = By.id("last_name");
    By address = By.id("address");
    By ccNum = By.id("cc_num");
    By bookBtn = By.id("book_now");

    public bookhotel(WebDriver driver) {
        this.driver = driver;
    }

    public void bookHotel() {
        driver.findElement(firstName).sendKeys("John");
        driver.findElement(lastName).sendKeys("Doe");
        driver.findElement(address).sendKeys("India");
        driver.findElement(ccNum).sendKeys("1234567890123456");
        driver.findElement(bookBtn).click();
    }
}
