package com.solvd.carina.mobilenative.pages.android;

import com.solvd.carina.mobilenative.components.ProductItem;
import com.solvd.carina.mobilenative.pages.common.CatalogScreenBase;
import com.zebrunner.carina.utils.factory.DeviceType;
import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebDriver;

import java.util.List;

@DeviceType(pageType = DeviceType.Type.ANDROID_PHONE, parentClass = CatalogScreenBase.class)
public class CatalogScreen extends CatalogScreenBase {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"PRODUCTS\")")
    private ExtendedWebElement title;

    @AndroidFindBy(accessibility = "test-Item")
    private List<ProductItem> productList;

    public CatalogScreen(WebDriver driver) {
        super(driver);
    }

    public void waitUntilOpened() {
        if (!title.isElementPresent(EXPLICIT_TIMEOUT)) {
            throw new IllegalStateException("Catalog screen did not open.");
        }
    }

    @Override
    public List<ProductItem> getProductList() {
        return productList;
    }

    @Override
    public ExtendedWebElement getCatalogTitle() {
        return title;
    }

    public ProductItem getProductByTitle(String expectedTitle) {
        return productList.stream()
                .filter(product -> product.getTitle().equalsIgnoreCase(expectedTitle))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found in catalog: " + expectedTitle
                ));
    }

}