package com.solvd.carina.mobileNative.pages.common;

import com.solvd.carina.mobileNative.data.model.UserType;
import org.openqa.selenium.WebDriver;

public abstract class LogInScreenBase extends ScreenBase {

  public abstract void typeUsername(String username);
  public abstract void typePassword(String password);
  public abstract void clickLoginButton();
  public abstract void chooseUser(UserType userType);
  public abstract void fillUserInfo(UserType userType);
  public abstract boolean isUserNameInputVisible();
  public abstract boolean isPasswordInputVisible();
  public abstract boolean isLoginButtonVisible();

  public LogInScreenBase(WebDriver driver) {
    super(driver);
  }

}
