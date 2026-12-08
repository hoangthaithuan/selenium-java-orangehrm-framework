package pageUIs;

public class PersonalDetailPageUI {
    public static final String FIRST_NAME_TEXTBOX = "//input[@name='firstName']";
    public static final String LAST_NAME_TEXTBOX = "//input[@name='lastName']";
    public static final String EMPLOYEE_ID_TEXTBOX = "//label[text()='Employee Id']/parent::div/following-sibling::div/input";

    public static final String ACCOUNT_BUTTON = "//span[@class='oxd-userdropdown-tab']";
    public static final String LOGOUT_BUTTON = "//a[text()='Logout']//parent::li";
    public static final String SAVE_BUTTON = "(//button[contains(string(), 'Save')])[1]";
}
