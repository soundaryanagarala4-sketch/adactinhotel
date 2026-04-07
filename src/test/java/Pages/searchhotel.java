package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class searchhotel {
    WebDriver driver;

    By location = By.id("location");
    By hotel = By.id("hotels");
    By roomType = By.id("room_type");
    By searchBtn = By.id("Submit");

    public searchhotel(WebDriver driver) {
        this.driver = driver;
    }

    public void searchHotel() {
        driver.findElement(location).sendKeys("Sydney");
        driver.findElement(hotel).sendKeys("Hotel Creek");
        driver.findElement(roomType).sendKeys("Standard");
        driver.findElement(searchBtn).click();
    }

	public void searchhotel() {
		// TODO Auto-generated method stub
		
	}
}