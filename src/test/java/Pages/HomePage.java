package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage {

    WebDriver driver;

    List<WebElement> elements;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getElements() {
        return driver.findElements(By.className("card-body"));
    }

    //-----------------------------

    public void clickOnElements() {
        for (int i = 0; i < getElements().size(); i++) {
            if (getElements().get(i).getText().equals("Elements")) {
                getElements().get(i).click();
                break;
            }
        }
    }

    public void clickOnCardName(String cardName) {
        for (int i = 0; i < getElements().size(); i++) {
            if (getElements().get(i).getText().equals(cardName)) {
                getElements().get(i).click();
                break;
            }
        }
    }




}