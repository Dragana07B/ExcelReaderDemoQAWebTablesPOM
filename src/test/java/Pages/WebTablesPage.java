package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WebTablesPage {

    WebDriver driver;
    WebElement addButton;
    WebElement firstNameField;
    WebElement lastNameField;
    WebElement emailField;
    WebElement ageField;
    WebElement salaryField;
    WebElement departmentField;
    WebElement submitButton;
    WebElement deleteRecord1;
    WebElement deleteRecord2;
    WebElement deleteRecord3;
    List<WebElement> deleteButton;
    List<WebElement> rowContent;

    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getAddButton() {
        return driver.findElement(By.id("addNewRecordButton"));
    }

    public WebElement getFirstNameField() {
        return driver.findElement(By.id("firstName"));
    }

    public WebElement getLastNameField() {
        return driver.findElement(By.id("lastName"));
    }

    public WebElement getEmailField() {
        return driver.findElement(By.id("userEmail"));
    }

    public WebElement getAgeField() {
        return driver.findElement(By.id("age"));
    }

    public WebElement getSalaryField() {
        return driver.findElement(By.id("salary"));
    }

    public WebElement getDepartmentField() {
        return driver.findElement(By.id("department"));
    }

    public WebElement getSubmitButton() {
        return driver.findElement(By.id("submit"));
    }

    /*
    public WebElement getDeleteRecord1() {
        return driver.findElement(By.id("delete-record-1"));
    }

    public WebElement getDeleteRecord2() {
        return driver.findElement(By.id("delete-record-2"));
    }

    public WebElement getDeleteRecord3() {
        return driver.findElement(By.id("delete-record-3"));
    }*/

    //mogu da svaki record brisem pojedinacno, ali ako ih ima mnogo, nema smisla

    /*
    public List<WebElement> getDeleteButton() {
        return driver.findElements(By.cssSelector("span[id^='delete-record-']"));
    }*/

    //jedan nacin da se dodje do selektora (podsetnik)

    public List<WebElement> getDeleteButton() {
        return driver.findElements(By.cssSelector("span[title='Delete']"));
    }

    public List<WebElement> getRowContent() {
        return driver.findElements(By.className("rt-tr-group"));
    }

    public List<WebElement> getCell() {
        return driver.findElements(By.className("rt-td"));
    }

    //------------------------------

    public void clickOnAddButton() {
        getAddButton().click();
    }

    public void inputFirstName(String firstName) {
        getFirstNameField().clear();
        getFirstNameField().sendKeys(firstName);
    }

    public void inputLastName(String lastName) {
        getLastNameField().clear();
        getLastNameField().sendKeys(lastName);
    }

    public void inputEmail(String email) {
        getEmailField().clear();
        getEmailField().sendKeys(email);
    }

    public void inputAge(String age) {
        getAgeField().clear();
        getAgeField().sendKeys(age);
    }

    public void inputSalary(String salary) {
        getSalaryField().clear();
        getSalaryField().sendKeys(salary);
    }

    public void inputDepartment(String department) {
        getDepartmentField().clear();
        getDepartmentField().sendKeys(department);
    }

    public void clickOnSubmitButton() {
        getSubmitButton().click();
    }

    public void clickOnDeleteButton() {
        getDeleteButton().get(0).click();
    }

}