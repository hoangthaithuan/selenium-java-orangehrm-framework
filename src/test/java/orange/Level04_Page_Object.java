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

        loginPage = new LoginPO();
    }

    @Test
    public void Employee_01_CreateNewEmployee() {
        // Action Login Page
        loginPage.enterToUsernameTextbox("Admin");
        loginPage.enterToPasswordTextbox("admin123");
        loginPage.clickToLoginButton();

        // Action Dashboard Page
        dashboardPage = new DashboardO();
        dashboardPage.clickToPIMModule();

        // Action EmployeeList Page
        employeeListPage = new EmployeeListPO();
        employeeListPage.clickToAddEmployeeTab();

        // Action Add Page
        addEmployeePage = new AddEmployeePO();
        addEmployeePage.enterToFirstNameTextbox("");
        addEmployeePage.enterToLastNameTextbox("");
        employeeID = addEmployeePage.getEmployeeID();
        addEmployeePage.clickToSaveButton();

        personalDetailPage = new PersonalDetailPO();
        Assert.assertEquals(personalDetailPage.getFirstNameValue(), "");
        Assert.assertEquals(personalDetailPage.getMiddleNameValue(), "");
        Assert.assertEquals(personalDetailPage.getLastNameValue(), "");
        Assert.assertEquals(personalDetailPage.getEmployeeIDValue(), employeeID);
    }

    @Test
    public void Employee_02_EditEmployee() {

    }

    @AfterClass
    public void afterClass() {
        driver.quit();
    }

    private WebDriver driver;
    private BasePage basePage;
    private String appUrl;
    private LoginPO loginPage;
    private DashboardO dashboardPage;
    private EmployeeListPO employeeListPage;
    private AddEmployeePO addEmployeePage;
    private PersonalDetailPO personalDetailPage;
    private String employeeID;

}
