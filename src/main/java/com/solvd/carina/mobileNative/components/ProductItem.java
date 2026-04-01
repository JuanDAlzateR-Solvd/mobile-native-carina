package com.solvd.carina.mobilenative.components;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractUIObject;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;

public class ProductItem extends AbstractUIObject {

    @AndroidFindBy(accessibility = "test-Item title")
    private ExtendedWebElement title;

    @AndroidFindBy(accessibility = "test-Price")
    private ExtendedWebElement price;

    @AndroidFindBy(accessibility = "test-ADD TO CART")
    private ExtendedWebElement addToCartButton;

    public ProductItem(WebDriver driver, SearchContext searchContext) {
        super(driver, searchContext);
    }

    public String getTitle() {
        return title.getAttribute("text");
    }

    public String getPrice() {
        return price.getAttribute("text");
    }

    public void tapAddToCart() {
        addToCartButton.click();
    }
}