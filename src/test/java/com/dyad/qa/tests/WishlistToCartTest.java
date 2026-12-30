package com.dyad.qa.tests;

import com.dyad.qa.driver.DriverFactory;
import com.dyad.qa.pages.*;
import com.dyad.qa.utils.TestData;
import com.dyad.qa.utils.TestData.Customer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.List;

public class WishlistToCartTest extends BaseTest {
    private static final Logger log = LogManager.getLogger(WishlistToCartTest.class);

    @Test(description = "Scenario 5 - complete wishlist to cart journey, subtotal, invalid coupon and logout")
    public void wishlistToCartValidation() {
        Customer customer = TestData.newCustomer();
        RegistrationPage registration = new RegistrationPage();
        SearchPage search = new SearchPage();
        WishlistPage wishlist = new WishlistPage();
        CartPage cart = new CartPage();
        HeaderPage header = new HeaderPage();

        log.info("Starting Scenario 5 with generated customer email: {}", customer.email());

        // Step 1: Register a unique customer.
        registration.register(customer);
        Assert.assertTrue(registration.successMessage().contains("Your registration completed"),
                "Registration success message should be displayed.");
        Assert.assertTrue(registration.registeredEmailVisible(customer.email()),
                "Registered customer email should be visible in header.");
        log.info("ASSERT PASS: customer registration successful.");

        // Step 2 and 3: Search for books and add two products to wishlist.
        List<String> selectedProducts = search.searchAndAddTwoBooksToWishlist("Fiction");
        log.info("Products selected for wishlist: {}", selectedProducts);

        // Step 3 validation: exactly two products in wishlist.
        wishlist.open();
        List<String> wishlistProducts = wishlist.productNames();
        Assert.assertEquals(wishlistProducts.size(), 2, "Wishlist must contain exactly two products.");
        Assert.assertTrue(wishlistProducts.containsAll(selectedProducts),
                "Wishlist should contain the two products selected from search results.");
        log.info("ASSERT PASS: two selected products are present in wishlist.");

        // Step 4: Move both wishlist products to cart.
        wishlist.moveAllProductsToCart();
        cart.open();
        List<CartPage.CartItem> cartItems = cart.getItems();
        List<String> cartNames = cartItems.stream().map(CartPage.CartItem::name).toList();
        Assert.assertEquals(cartNames.size(), 2, "Cart must contain two products after migration.");
        Assert.assertTrue(cartNames.containsAll(selectedProducts), "Both wishlist products should be in cart.");
        log.info("ASSERT PASS: wishlist products migrated to cart.");

        // Step 5 and 6: Set one quantity to two and validate live subtotal.
        cart.setQuantity(selectedProducts.get(0), 2);
        CartPage.CartItem changedItem = cart.getItems().stream()
                .filter(item -> item.name().equals(selectedProducts.get(0))).findFirst()
                .orElseThrow(() -> new AssertionError("Updated product missing from cart."));
        Assert.assertEquals(changedItem.quantity(), 2, "Selected product quantity should be updated to 2.");

        BigDecimal expectedSubtotal = cart.calculateExpectedSubtotal();
        BigDecimal actualSubtotal = cart.displayedSubtotal();
        Assert.assertEquals(actualSubtotal.compareTo(expectedSubtotal), 0,
                "Displayed subtotal should equal the sum of live unit prices multiplied by quantities.");
        log.info("ASSERT PASS: subtotal matches. expected={}, actual={}", expectedSubtotal, actualSubtotal);

        // Step 7: Invalid coupon must be rejected with visible feedback.
        String couponMessage = cart.applyCoupon("INVALID-QA-COUPON-2026");
        Assert.assertFalse(couponMessage.isBlank(), "Invalid coupon should display a validation message.");
        Assert.assertTrue(couponMessage.toLowerCase().matches("(?s).*(coupon|discount|valid|apply).*"),
                "Coupon rejection should mention coupon/discount validation. Actual: " + couponMessage);
        log.info("ASSERT PASS: invalid coupon rejected. Message={}", couponMessage);

        // Step 8: Logout and verify anonymous state.
        header.logout();
        Assert.assertTrue(header.isLoggedOut(), "Log in link should be visible and Log out link absent after logout.");
        log.info("ASSERT PASS: user logged out successfully.");
    }
}
