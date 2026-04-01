package com.solvd.carina.mobilenative;

import com.solvd.carina.mobilenative.data.model.TestUser;
import com.solvd.carina.mobilenative.data.model.TestUsers;
import com.solvd.carina.mobilenative.data.model.UserType;
import com.solvd.carina.mobilenative.pages.common.CatalogScreenBase;
import com.solvd.carina.mobilenative.pages.common.LogInScreenBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LogInTest extends BaseTest {

    @Test(testName = "Valid user can log in successfully - LOGIN-001",
            description = "Verify that a valid user can authenticate successfully and access the product catalog after login.")
    public void VerifyLogInWithValidUser() {

        LogInScreenBase logInScreen =initPage(LogInScreenBase.class);

        assertLoginElementsVisible(logInScreen);

        UserType userType=UserType.STANDARD;

        logInScreen.fillUserInfo(userType);

        assertUserInfoIsEntered(logInScreen,userType);
        CatalogScreenBase catalogScreen = logInScreen.clickLoginButton();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(catalogScreen.isVisible(),"catalog screen is not visible.");
        softAssert.assertTrue(catalogScreen.isProductListVisible(),"products are not visible.");

        softAssert.assertAll();
    }

    @Test(testName = "Invalid user cannot log in- LOGIN-002",
            description = "Verify that login is rejected when invalid credentials are entered and that the user remains unauthorized.")
    public void VerifyLogInWithInvalidUser() {
        String ERROR_MESSAGE="Sorry, this user has been locked out.";

        LogInScreenBase logInScreen =initPage(LogInScreenBase.class);

        assertLoginElementsVisible(logInScreen);

        UserType userType=UserType.LOCKED_OUT;

        logInScreen.fillUserInfo(userType);

        assertUserInfoIsEntered(logInScreen,userType);

        CatalogScreenBase catalogScreen=logInScreen.clickLoginButton();

        Assert.assertEquals(logInScreen.getErrorMessageText(),ERROR_MESSAGE,"Error message is incorrect.");

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertFalse(catalogScreen.isVisible(),"catalog screen is visible.");
        softAssert.assertTrue(logInScreen.isVisible(),"login screen is not visible.");
        softAssert.assertAll();
    }

    @Test(testName = "Problem user can log in susccessfully - LOGIN-003",
            description = "Verify that a problem user can authenticate successfully and access the product catalog after login.")
    public void VerifyLogInWithProblemUser() {

        LogInScreenBase logInScreen =initPage(LogInScreenBase.class);

        assertLoginElementsVisible(logInScreen);

        UserType userType=UserType.PROBLEM;

        logInScreen.fillUserInfo(userType);

        assertUserInfoIsEntered(logInScreen,userType);

        CatalogScreenBase catalogScreen = logInScreen.clickLoginButton();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(catalogScreen.isVisible(),"catalog screen is not visible.");
        softAssert.assertTrue(catalogScreen.isProductListVisible(),"products are not visible.");

        //assert right add product to cart button doesn't work.

        softAssert.assertAll();
    }

    public void assertLoginElementsVisible(LogInScreenBase logInScreen) {
        Assert.assertTrue(logInScreen.isUserNameInputVisible(), "Username input is not visible");
        Assert.assertTrue(logInScreen.isPasswordInputVisible(), "Password input is not visible");
        Assert.assertTrue(logInScreen.isLoginButtonVisible(), "Login button is not visible");
    }

    public void assertUserInfoIsEntered(LogInScreenBase logInScreen, UserType userType) {
        TestUser testUser= TestUsers.byType(userType);
        Assert.assertEquals(logInScreen.getUsernameValue(), testUser.getUsername(),"Username value doesn't match");
        Assert.assertEquals(logInScreen.getPasswordValue().length(), testUser.getPassword().length(), "Password length doesn't match");
    }

}