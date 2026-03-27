package com.solvd.carina.mobileNative;

import com.solvd.carina.mobileNative.data.model.UserType;
import com.solvd.carina.mobileNative.pages.common.LogInScreenBase;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Arrays;

public class LogInTest extends BaseTest {

    @Test(testName = "Login with user - LOGIN-001",
            description = "logs in with the user",
            dataProvider = "Users Type Provider")
    public void VerifyLogInWithUser(UserType userType) {
        LogInScreenBase logInScreen =initPage(LogInScreenBase.class);
        logInScreen.chooseUser(userType);
        pause(5);
    }

    //Data Providers
    @DataProvider(name = "Users Type Provider")
    public Object[][] usersType() {
        return Arrays.stream(UserType.values())
                .map(type -> new Object[]{type})
                .toArray(Object[][]::new);
    }

}
