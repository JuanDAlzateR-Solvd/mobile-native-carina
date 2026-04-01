package com.solvd.carina.mobilenative.pages.android;

import com.solvd.carina.mobilenative.context.TestSessionContext;
import com.solvd.carina.mobilenative.data.model.TestUser;
import com.solvd.carina.mobilenative.data.model.TestUsers;
import com.solvd.carina.mobilenative.data.model.UserType;
import com.solvd.carina.mobilenative.pages.common.LogInScreenBase;
import com.zebrunner.carina.utils.factory.DeviceType;
import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.locator.ExtendedFindBy;
import org.openqa.selenium.WebDriver;

@DeviceType(pageType = DeviceType.Type.ANDROID_PHONE, parentClass = LogInScreenBase.class)
public class LogInScreen extends LogInScreenBase {

    @ExtendedFindBy(accessibilityId = "test-Username")
    private ExtendedWebElement userNameInput;

    @ExtendedFindBy(accessibilityId = "test-Password")
    private ExtendedWebElement passwordInput;

    @ExtendedFindBy(accessibilityId = "test-LOGIN")
    private ExtendedWebElement loginButton;

    @ExtendedFindBy(androidUIAutomator = "new UiSelector().text(\"standard_user\")")
    private ExtendedWebElement standardUser;

    @ExtendedFindBy(androidUIAutomator = "new UiSelector().text(\"locked_out_user\")")
    private ExtendedWebElement lockedOutUser;

    @ExtendedFindBy(androidUIAutomator = "new UiSelector().text(\"problem_user\")")
    private ExtendedWebElement problemUser;


    public LogInScreen(WebDriver driver) {
        super(driver);
        logger.info("Initializing LogInScreen ANDROID with driver");
    }

    @Override
    public void typeUsername(String username) {
        userNameInput.type(username);
    }

    @Override
    public void typePassword(String password) {
        passwordInput.type(password);
    }

    @Override
    public void clickLoginButton() {
        loginButton.click();
    }

    @Override
    public void chooseUser(UserType userType){
       ExtendedWebElement userAutoFill = getUserAutoFill(userType);
       userAutoFill.click();
       TestSessionContext.setCurrentUser(TestUsers.byType(userType));
    }

    @Override
    public void fillUserInfo(UserType userType){
        TestUser testUser=TestUsers.byType(userType);
        typeUsername(testUser.getUsername());
        typePassword(testUser.getPassword());
        TestSessionContext.setCurrentUser(testUser);
    }

    private ExtendedWebElement getUserAutoFill(UserType userType){
        return switch (userType) {
            case STANDARD -> standardUser;
            case LOCKED_OUT -> lockedOutUser;
            case PROBLEM -> problemUser;
        };
    }

}
