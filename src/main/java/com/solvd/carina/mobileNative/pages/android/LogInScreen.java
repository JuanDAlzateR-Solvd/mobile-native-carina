package com.solvd.carina.mobilenative.pages.android;

import com.solvd.carina.mobilenative.data.model.UserType;
import com.solvd.carina.mobilenative.pages.common.LogInScreenBase;
import com.zebrunner.carina.utils.factory.DeviceType;
import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.locator.ExtendedFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@DeviceType(pageType = DeviceType.Type.ANDROID_PHONE, parentClass = LogInScreenBase.class)
public class LogInScreen extends LogInScreenBase {

    //Change locators for AndroidFindBy??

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

    @ExtendedFindBy(accessibilityId = "test-Error message")
    private ExtendedWebElement errorMessageContainer;

    @ExtendedFindBy(androidUIAutomator = "new UiSelector().text(\"Sorry, this user has been locked out.\")")
    private ExtendedWebElement lockedOutUserMessage;

    public LogInScreen(WebDriver driver) {
        super(driver);
        logger.info("Initializing LogInScreen ANDROID with driver");
    }

    @Override
    public ExtendedWebElement getUserNameInput() {
        return userNameInput;
    }

    @Override
    public ExtendedWebElement getPasswordInput() {
        return passwordInput;
    }

    @Override
    public ExtendedWebElement getLoginButton() {
        return loginButton;
    }

    @Override
    public String getErrorMessageText() {
        ExtendedWebElement errorText = errorMessageContainer.findExtendedWebElement(
                By.className("android.widget.TextView")
        );
        String errorMessageText = errorText.getAttribute("text");
        logger.debug("getErrorMessageText() = {}", errorMessageText);
        return errorMessageText;
    }

    @Override
    protected ExtendedWebElement getUserAutoFill(UserType userType){
        return switch (userType) {
            case STANDARD -> standardUser;
            case LOCKED_OUT -> lockedOutUser;
            case PROBLEM -> problemUser;
        };
    }



}