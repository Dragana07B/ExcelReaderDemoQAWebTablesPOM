package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SidebarPage {

    WebDriver driver;
    List<WebElement> listOfSidebarButtons;

    public SidebarPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getListOfSidebarButtons() {
        return driver.findElements(By.className("text"));
    }

    //----------------------------

    public void clickOnSidebarButton(String buttonName) {
        for (int i = 0; i < getListOfSidebarButtons().size(); i++) {
            if (getListOfSidebarButtons().get(i).getText().equals(buttonName)) {
                getListOfSidebarButtons().get(i).click();
                break;
            }
        }
    }

}