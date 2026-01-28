package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.SidebarPage;
import Pages.SidebarPage;
import Pages.WebTablesPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebTablesTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://demoqa.com/");

        homePage = new HomePage(driver);
        sidebarPage = new SidebarPage(driver);
        webTablesPage = new WebTablesPage(driver);
    }

    public void addRecord(String firstName, String lastName, String email, String age, String salary, String department) {
        webTablesPage.clickOnAddButton();
        webTablesPage.inputFirstName(firstName);
        webTablesPage.inputLastName(lastName);
        webTablesPage.inputAge(age);
        webTablesPage.inputEmail(email);
        webTablesPage.inputSalary(salary);
        webTablesPage.inputDepartment(department);
        webTablesPage.clickOnSubmitButton();
    }

    public void deleteAllRecords() {
        int j = webTablesPage.getDeleteButton().size();
        for (int i = 0; i < j; i++) {
            webTablesPage.clickOnDeleteButton();
        }
    }

    @Test
    public void userCanAddRecord() {
        String firstName = "Mia";
        String lastName = "Miamia";
        String email = "mmia@mail.com";
        String age = "30";
        String salary = "95000";
        String department = "QAtester";
        //homePage.clickOnElements();
        homePage.clickOnCardName("Elements");
        sidebarPage.clickOnSidebarButton("Web Tables");
        deleteAllRecords();
        addRecord(firstName, lastName, email, age, salary, department);
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(firstName));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(lastName));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(age));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(email));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(salary));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(department));
    }

    @Test
    public void userCanAddRecords() {
        String firstName1 = "Ani";
        String lastName1 = "Ann";
        String email1 = "a.ann@mail.com";
        String age1 = "27";
        String salary1 = "100000";
        String department1 = "Regional manager";
        //-----------
        String firstName2 = "Bo";
        String lastName2 = "Boe";
        String email2 = "b.Boe@mail.com";
        String age2 = "45";
        String salary2 = "250000";
        String department2 = "Sales";
        //-----------
        String firstName3 = "Kee";
        String lastName3 = "Ka";
        String email3 = "kee.Ka@mail.com";
        String age3 = "32";
        String salary3 = "115000";
        String department3 = "Customer service";
        //-----------
        homePage.clickOnCardName("Elements");
        sidebarPage.clickOnSidebarButton("Web Tables");
        deleteAllRecords();

        addRecord(firstName1, lastName1, email1, age1, salary1, department1);
        addRecord(firstName2, lastName2, email2, age2, salary2, department2);
        addRecord(firstName3, lastName3, email3, age3, salary3, department3);

        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(firstName1));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(lastName1));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(age1));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(email1));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(salary1));
        Assert.assertTrue(webTablesPage.getRowContent().get(0).getText().contains(department1));

        Assert.assertTrue(webTablesPage.getRowContent().get(1).getText().contains(firstName2));
        Assert.assertTrue(webTablesPage.getRowContent().get(1).getText().contains(lastName2));
        Assert.assertTrue(webTablesPage.getRowContent().get(1).getText().contains(age2));
        Assert.assertTrue(webTablesPage.getRowContent().get(1).getText().contains(email2));
        Assert.assertTrue(webTablesPage.getRowContent().get(1).getText().contains(salary2));
        Assert.assertTrue(webTablesPage.getRowContent().get(1).getText().contains(department2));

        Assert.assertTrue(webTablesPage.getRowContent().get(2).getText().contains(firstName3));
        Assert.assertTrue(webTablesPage.getRowContent().get(2).getText().contains(lastName3));
        Assert.assertTrue(webTablesPage.getRowContent().get(2).getText().contains(age3));
        Assert.assertTrue(webTablesPage.getRowContent().get(2).getText().contains(email3));
        Assert.assertTrue(webTablesPage.getRowContent().get(2).getText().contains(salary3));
        Assert.assertTrue(webTablesPage.getRowContent().get(2).getText().contains(department3));
    }

    @Test
    public void userCanAddMultipleRecords() {
        homePage.clickOnCardName("Elements");
        sidebarPage.clickOnSidebarButton("Web Tables");
        deleteAllRecords();

        int j = 0;
        for (int i = 0; i < excelReader.getLastRow("TestData"); i++) {

            String firstName = excelReader.getStringData("TestData", i+1, 0);
            String lastName = excelReader.getStringData("TestData", i+1, 1);
            String email = excelReader.getStringData("TestData", i+1,2);
            String age = String.valueOf(excelReader.getIntegerData("TestData", i+1, 3));
            String salary = String.valueOf(excelReader.getIntegerData("TestData", i+1, 4));
            String department = excelReader.getStringData("TestData", i+1, 5);

            addRecord(firstName, lastName, email, age, salary, department);

            /*Assert.assertTrue(webTablesPage.getRowContent().get(i).getText().contains(firstName));
            Assert.assertTrue(webTablesPage.getRowContent().get(i).getText().contains(lastName));
            Assert.assertTrue(webTablesPage.getRowContent().get(i).getText().contains(age));
            Assert.assertTrue(webTablesPage.getRowContent().get(i).getText().contains(email));
            Assert.assertTrue(webTablesPage.getRowContent().get(i).getText().contains(salary));
            Assert.assertTrue(webTablesPage.getRowContent().get(i).getText().contains(department));*/

            //Ove asertacije su dobre, ali nisu dovoljno prezcizne. Samo proveravam da li u odredjenom redu ima ime,prezime, ili neki drugi podatak.
            //Ne proverava da li je podatak firstName, bas u koloni "FirstName".
            //Zato pisem nove preciznije asertacije:

            Assert.assertTrue(webTablesPage.getCell().get(j).getText().equals(firstName));
            Assert.assertTrue(webTablesPage.getCell().get(j+1).getText().equals(lastName));
            Assert.assertTrue(webTablesPage.getCell().get(j+2).getText().equals(age));
            Assert.assertTrue(webTablesPage.getCell().get(j+3).getText().equals(email));
            Assert.assertTrue(webTablesPage.getCell().get(j+4).getText().equals(salary));
            Assert.assertTrue(webTablesPage.getCell().get(j+5).getText().equals(department));

            j = j + 7;

            // j+6 je action kolona sa add i delete record pa nju preksacem
            // zato je u svakoj iteraciji j=j+7
        }

    }


}