package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class selecthotel {
    WebDriver driver;

    By selectRadio = By.id("radiobutton_0");
    By continueBtn = By.id("continue");

    public selecthotel(WebDriver driver) {
        this.driver = driver;
    }

    public void selectHotel() {
        driver.findElement(selectRadio).click();
        driver.findElement(continueBtn).click();
    }
}