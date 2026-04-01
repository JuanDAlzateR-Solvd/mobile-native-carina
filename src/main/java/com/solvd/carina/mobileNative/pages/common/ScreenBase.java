package com.solvd.carina.mobilenative.pages.common;

import com.solvd.carina.mobilenative.actions.UIActions;
import com.solvd.carina.mobilenative.wait.LoaderHandler;
import com.solvd.carina.mobilenative.wait.Timeouts;
import com.solvd.carina.mobilenative.wait.WaitUtil;
import com.zebrunner.carina.webdriver.decorator.PageOpeningStrategy;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class ScreenBase extends AbstractPage {

    protected final Logger logger = LoggerFactory.getLogger(getClass());

    private static final By LOADER = By.cssSelector(".loader, .spinner, .loading");

    protected LoaderHandler loaderHandler;

    protected final WaitUtil waitUtil;

    protected final UIActions uIActions;

    protected ScreenBase(WebDriver driver) {
        super(driver);

        this.waitUtil = new WaitUtil(getDriver());

        this.uIActions = new UIActions(getDriver());

        setPageOpeningStrategy(PageOpeningStrategy.BY_ELEMENT);

        logger.debug("Screen created | Thread: {} | Driver: {}",
                Thread.currentThread().threadId(),
                System.identityHashCode(driver));
    }

    public void waitUntilPageIsReady(boolean waitForLoader) {
        logger.debug("Waiting for page: {}", getClass().getSimpleName());

        getUiLoadedMarker().assertElementPresent(Timeouts.MEDIUM);
    }

    public void waitUntilPageIsReady() {
        waitUntilPageIsReady(false);
    }

    public void acceptAlert() {
        getDriver().switchTo().alert().accept();
    }

    public boolean isVisible() {

        if (getUiLoadedMarker().isElementPresent(Timeouts.MEDIUM)) {
            return getUiLoadedMarker().isVisible(Timeouts.SHORT);
        }
        return false;
    }

}