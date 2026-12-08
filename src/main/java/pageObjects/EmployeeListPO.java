package pageObjects;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.EmployeeListPageUI;

public class EmployeeListPO extends BasePage {
    private WebDriver driver;

    public EmployeeListPO(WebDriver driver) {
        this.driver = driver;
    }

    public void clickToAddEmployeeTab() {
        waitForElementClickable(driver, EmployeeListPageUI.ADD_EMPLOYEE_BUTTON);
        clickToElement(driver, EmployeeListPageUI.ADD_EMPLOYEE_BUTTON);
    }

    public void clickToEditButton() {
        waitForElementClickable(driver, EmployeeListPageUI.EDIT_EMPLOYEE_BUTTON);
        clickToElement(driver, EmployeeListPageUI.EDIT_EMPLOYEE_BUTTON);
    }
}
