
package com.dyad.qa.pages;

import com.dyad.qa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SearchPage extends BasePage {

    private final By searchBox = By.id("small-searchterms");
    private final By searchButton = By.cssSelector("input.button-1.search-box-button");
    private final By productCards = By.cssSelector("div.product-grid>div.item-box div.picture");
    private final By productTitles = By.cssSelector(".product-title a");

    // Wishlist button on the product details page
    private final By addToWishlistButton = By.cssSelector("input[id^='add-to-wishlist-button']");

    public void SearchResult(String keyword) {

        driver.findElement(searchBox).sendKeys(keyword);
        click(searchButton);
    }
public boolean getSearchResult(){
    return driver.findElements(productCards).size()>0;

}

    public List<String> searchAndAddTwoBooksToWishlist(String keyword) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WaitUtils.visible(searchBox).clear();
        driver.findElement(searchBox).sendKeys(keyword);
        click(searchButton);

        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));

        // Collect product names and URLs before navigating away
        List<WebElement> cards = driver.findElements(productCards);
        List<String> productNames = new ArrayList<>();
        List<String> productUrls = new ArrayList<>();

        for (WebElement card : cards) {

            /*if (productUrls.size() == 2) {
                break;}
*/

            card.click();
            if (driver.findElement(addToWishlistButton).isDisplayed()) {
                driver.findElement(addToWishlistButton).click();
                driver.navigate().back();
            }

            List<WebElement> titles = card.findElements(productTitles);

            if (titles.isEmpty()) {
                continue;
            }
            WebElement title = titles.get(0);
            String name = title.getText().trim();
            String url = title.getAttribute("href");

            if (url != null && !url.isBlank()) {
                productNames.add(name);
                productUrls.add(url);
            }
        }

        if (productUrls.size() < 2) {
            throw new IllegalStateException(
                    "Expected at least two search results, but found " + productUrls.size());
        }
        List<String> addedProducts = new ArrayList<>();

        // Open each product details page and add it to wishlist
        for (int i = 0; i < productUrls.size(); i++) {

            driver.get(productUrls.get(i));
            WebElement wishlistButton = wait.until(
                    ExpectedConditions.elementToBeClickable(addToWishlistButton));
            wishlistButton.click();
            addedProducts.add(productNames.get(i));
            System.out.println("Added to wishlist: " + productNames.get(i));

            // Return to search results before processing next product
            driver.navigate().back();
            wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
        }

        return addedProducts;
    }
}
