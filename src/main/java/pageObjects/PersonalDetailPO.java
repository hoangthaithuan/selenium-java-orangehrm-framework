package pageObjects;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.PersonalDetailPageUI;

public class PersonalDetailPO extends BasePage {
    private WebDriver driver;

    public PersonalDetailPO(WebDriver driver) {
        this.driver = driver;
    }
    public String getFirstNameValue() {
        waitForElementVisible(driver, PersonalDetailPageUI.FIRST_NAME_TEXTBOX);
        return getElementDOMProperty(driver, PersonalDetailPageUI.FIRST_NAME_TEXTBOX, "value");
    }

    public String getLastNameValue() {
        waitForElementVisible(driver, PersonalDetailPageUI.LAST_NAME_TEXTBOX);
        return getElementDOMProperty(driver, PersonalDetailPageUI.LAST_NAME_TEXTBOX, "value");
    }

    public String getEmployeeIDValue() {
        waitForElementVisible(driver, PersonalDetailPageUI.EMPLOYEE_ID_TEXTBOX);
        return getElementDOMProperty(driver, PersonalDetailPageUI.EMPLOYEE_ID_TEXTBOX, "value");
    }

    public void clickToAccountButton() {
        waitForElementVisible(driver, PersonalDetailPageUI.ACCOUNT_BUTTON);
        clickToElement(driver, PersonalDetailPageUI.ACCOUNT_BUTTON);
    }

    public void clickToLogoutButton() {
        waitForElementVisible(driver, PersonalDetailPageUI.LOGOUT_BUTTON);
        clickToElement(driver, PersonalDetailPageUI.LOGOUT_BUTTON);
    }

    public void changeEmployeeFirstName(String newFirstName) {
        waitForElementVisible(driver, PersonalDetailPageUI.FIRST_NAME_TEXTBOX);
        replaceElementValue(driver, PersonalDetailPageUI.FIRST_NAME_TEXTBOX, newFirstName);
    }

    public void changeEmployeeLastName(String newLastName) {
        waitForElementVisible(driver, PersonalDetailPageUI.LAST_NAME_TEXTBOX);
        replaceElementValue(driver, PersonalDetailPageUI.LAST_NAME_TEXTBOX, newLastName);
    }

    public void clickToSaveButton() {
        waitForElementVisible(driver, PersonalDetailPageUI.SAVE_BUTTON);
        clickToElement(driver, PersonalDetailPageUI.SAVE_BUTTON);
    }
}
