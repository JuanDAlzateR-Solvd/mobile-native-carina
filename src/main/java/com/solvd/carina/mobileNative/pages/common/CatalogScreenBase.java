package com.solvd.carina.mobilenative.pages.common;

import com.solvd.carina.mobilenative.components.ProductItem;
import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import org.openqa.selenium.WebDriver;

import java.util.List;

public abstract class CatalogScreenBase extends ScreenBase {

    public abstract List<ProductItem> getProductList();
    public abstract ExtendedWebElement getCatalogTitle();

    public CatalogScreenBase(WebDriver driver) {
      super(driver);
        setUiLoadedMarker(getCatalogTitle());
    }

    public boolean isProductListVisible() {
        ProductItem productItem= getProductList().getFirst();
        return productItem.isVisible();
    }

}
