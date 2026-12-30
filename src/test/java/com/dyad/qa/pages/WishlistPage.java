package com.dyad.qa.pages;

import com.dyad.qa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.List;

public class WishlistPage extends BasePage {
    private final By wishlistLink = By.cssSelector("a[href='/wishlist']");
    private final By wishlistRows = By.cssSelector(".wishlist-content table tbody tr");
    private final By productNames = By.cssSelector(".product a");
    private final By addToCartButton = By.id("add-to-cart");

    public void open() {
        click(wishlistLink);
        WaitUtils.visible(By.cssSelector(".wishlist-content"));
    }
    public List<String> productNames() {
        List<String> names = new ArrayList<>();
        for (WebElement row : driver.findElements(wishlistRows)) {
            List<WebElement> links = row.findElements(productNames);
            if (!links.isEmpty()) names.add(links.get(0).getText().trim());
        }
        return names;
    }
    public void moveAllProductsToCart() {
        List<WebElement> rows = driver.findElements(wishlistRows);
        int checked = 0;
        for (WebElement row : rows) {
            List<WebElement> boxes = row.findElements(By.cssSelector(
                    "input[name='addtocart'], input.add-to-cart-checkbox"));
            if (!boxes.isEmpty()) {
                WebElement box = boxes.get(0);
                if (!box.isSelected()) box.click();
                checked++;
            }
        }
        if (checked < 2) throw new IllegalStateException("Expected at least two selectable wishlist products; found " + checked);
        click(addToCartButton);
    }
}
