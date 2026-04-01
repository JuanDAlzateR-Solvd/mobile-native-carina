package com.solvd.carina.mobilenative.pages.common;

import com.solvd.carina.mobilenative.context.TestSessionContext;
import com.solvd.carina.mobilenative.data.model.TestUser;
import com.solvd.carina.mobilenative.data.model.TestUsers;
import com.solvd.carina.mobilenative.data.model.UserType;
import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import org.openqa.selenium.WebDriver;

public abstract class LogInScreenBase extends ScreenBase {

    protected abstract ExtendedWebElement getUserNameInput();
    protected abstract ExtendedWebElement getPasswordInput();
    protected abstract ExtendedWebElement getLoginButton();
    protected abstract ExtendedWebElement getUserAutoFill(UserType userType);
    public abstract String getErrorMessageText();

    public LogInScreenBase(WebDriver driver) {
        super(driver);
        setUiLoadedMarker(getLoginButton());
    }

    public void typeUsername(String username) {
        getUserNameInput().type(username);
    }

    public void typePassword(String password) {
        getPasswordInput().type(password);
    }

    public CatalogScreenBase clickLoginButton() {
        getLoginButton().click();
        return initPage(CatalogScreenBase.class);

    }

    public boolean isUserNameInputVisible(){
        return getUserNameInput().isVisible();
    }

    public boolean isPasswordInputVisible(){
        return getPasswordInput().isVisible();
    }

    public boolean isLoginButtonVisible(){
        return getLoginButton().isVisible();
    }

    public boolean areLoginElementsVisible(){
        return isUserNameInputVisible() && isPasswordInputVisible() && isLoginButtonVisible();
    }

    public String getUsernameValue(){
        String username = getUserNameInput().getAttribute("text");
        logger.debug("User Name Value is: {}",username);
        return username;
    }

    public String getPasswordValue(){
        return getPasswordInput().getAttribute("text");
    }

    /**
     * Selects a predefined user through the app's auto-fill option
     * and stores that user in the current test session context.
     *
     * @param userType the user type to be selected through auto-fill
     */
    public void chooseUser(UserType userType){
        ExtendedWebElement userAutoFill = getUserAutoFill(userType);
        userAutoFill.click();
        TestSessionContext.setCurrentUser(TestUsers.byType(userType));
    }

    /**
     * Resolves the credentials for the given user type, types them into
     * the login fields manually, and stores that user in the current
     * test session context.
     *
     * @param userType the user type whose credentials should be entered manually
     */
    public void fillUserInfo(UserType userType){
        TestUser testUser=TestUsers.byType(userType);
        typeUsername(testUser.getUsername());
        typePassword(testUser.getPassword());
        TestSessionContext.setCurrentUser(testUser);
    }

}