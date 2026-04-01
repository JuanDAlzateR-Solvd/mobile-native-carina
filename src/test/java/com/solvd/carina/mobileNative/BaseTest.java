package com.solvd.carina.mobilenative;

import com.solvd.carina.mobilenative.context.TestSessionContext;
import com.zebrunner.carina.core.IAbstractTest;
import org.testng.annotations.AfterMethod;


public class BaseTest implements IAbstractTest {

    @AfterMethod(alwaysRun = true)
    public void clearSessionContext() {
        TestSessionContext.clear();
    }

}
