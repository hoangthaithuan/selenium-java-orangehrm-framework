package orange;

import core.BasePage;
import core.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageObjects.*;

public class Level04_Page_Object extends BaseTest {

    @Parameters({"appUrl", "browser"})
    @BeforeClass
    public void beforeClass(String appUrl, String browserName) {
        this.appUrl = appUrl;
        basePage = BasePage.getBasePage();
        driver = getBrowserDriver(appUrl, browserName);

        loginPage = new LoginPO(driver);

        adminUsername = "Admin";
        adminPassword = "admin123";
        employeeFirstName = "Ronnie";
        employeeLastName = "Hoang";
    }

    @Test
    public void Employee_01_CreateNewEmployee() {
        // Action Login Page
        loginPage.enterToUsernameTextbox(adminUsername);
        loginPage.enterToPasswordTextbox(adminPassword);
        loginPage.clickToLoginButton();

        // Action Dashboard Page
        dashboardPage = new DashboardPO(driver);
        Assert.assertTrue(dashboardPage.isLoadingSpinnerInvisible(driver));
        dashboardPage.clickToPIMModule();

        // Action EmployeeList Page
        employeeListPage = new EmployeeListPO(driver);
        Assert.assertTrue(employeeListPage.isLoadingSpinnerInvisible(driver));
        employeeListPage.clickToAddEmployeeTab();

        // Action Add Page
        addEmployeePage = new AddEmployeePO(driver);
        Assert.assertTrue(addEmployeePage.isLoadingSpinnerInvisible(driver));

        addEmployeePage.enterToFirstNameTextbox(employeeFirstName);
        addEmployeePage.enterToLastNameTextbox(employeeLastName);
        employeeID = addEmployeePage.getEmployeeID();
        addEmployeePage.clickToSaveButton();
        Assert.assertTrue(addEmployeePage.isLoadingSpinnerInvisible(driver));

        personalDetailPage = new PersonalDetailPO(driver);
        Assert.assertTrue(personalDetailPage.isLoadingSpinnerInvisible(driver));

        Assert.assertEquals(personalDetailPage.getFirstNameValue(), employeeFirstName);
        Assert.assertEquals(personalDetailPage.getLastNameValue(), employeeLastName);
        Assert.assertEquals(personalDetailPage.getEmployeeIDValue(), employeeID);
    }

//    @Test
//    public void Employee_02_EditEmployee() {
//
//    }

    @AfterClass
    public void afterClass() {
        driver.quit();
    }

    private WebDriver driver;
    private BasePage basePage;
    private String appUrl;
    private LoginPO loginPage;
    private DashboardPO dashboardPage;
    private EmployeeListPO employeeListPage;
    private AddEmployeePO addEmployeePage;
    private PersonalDetailPO personalDetailPage;
    private String employeeID, adminUsername, adminPassword, employeeFirstName, employeeLastName;

}
