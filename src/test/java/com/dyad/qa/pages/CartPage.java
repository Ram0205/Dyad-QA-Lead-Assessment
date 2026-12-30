package com.dyad.qa.pages;

import com.dyad.qa.utils.MoneyUtils;
import com.dyad.qa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    private final By cartLink = By.cssSelector("a[href='/cart']");
    private final By rows = By.cssSelector("tr.cart-item-row");
    private final By subtotal = By.cssSelector(".order-subtotal .cart-total-right");
    private final By couponInput = By.id("discountcouponcode");
    private final By applyCoupon = By.id("applydiscountcouponcode");
    private final By couponError = By.cssSelector(".message-failure, .coupon-box .message");

    public record CartItem(String name, BigDecimal unitPrice, int quantity) {}

    public void open() {
        click(cartLink);
        WaitUtils.visible(By.cssSelector(".cart"));
    }
    public List<CartItem> getItems() {
        List<CartItem> items = new ArrayList<>();
        for (WebElement row : driver.findElements(rows)) {
            String name = row.findElement(By.cssSelector(".product a")).getText().trim();
            BigDecimal price = MoneyUtils.parse(row.findElement(By.cssSelector(".product-unit-price")).getText());
            int quantity = Integer.parseInt(row.findElement(By.cssSelector("input.qty-input")).getAttribute("value"));
            items.add(new CartItem(name, price, quantity));
        }
        return items;
    }
    public void setQuantity(String productName, int quantity) {
        for (WebElement row : driver.findElements(rows)) {
            String name = row.findElement(By.cssSelector(".product a")).getText().trim();
            if (name.equals(productName)) {
                WebElement qty = row.findElement(By.cssSelector("input.qty-input"));
                qty.clear();
                qty.sendKeys(String.valueOf(quantity));
                click(By.cssSelector("input[name='updatecart'], button[name='updatecart']"));
                WaitUtils.visible(By.cssSelector(".cart"));
                return;
            }
        }
        throw new IllegalArgumentException("Product not found in cart: " + productName);
    }
    public BigDecimal displayedSubtotal() {
        return MoneyUtils.parse(text(subtotal));
    }
    public BigDecimal calculateExpectedSubtotal() {
        return MoneyUtils.round(getItems().stream()
                .map(item -> item.unitPrice().multiply(BigDecimal.valueOf(item.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add));
    }
    public String applyCoupon(String code) {
        WaitUtils.visible(couponInput).clear();
        driver.findElement(couponInput).sendKeys(code);
        click(applyCoupon);
        return text(couponError);
    }
}
