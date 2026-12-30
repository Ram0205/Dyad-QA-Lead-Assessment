package com.dyad.qa.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class MoneyUtils {
    private MoneyUtils() {}
    public static BigDecimal parse(String displayedMoney) {
        String cleaned = displayedMoney.replace(",", "").replaceAll("[^0-9.\\-]", "");
        if (cleaned.isBlank()) throw new IllegalArgumentException("Cannot parse money from: " + displayedMoney);
        return new BigDecimal(cleaned).setScale(2, RoundingMode.HALF_UP);
    }
    public static BigDecimal round(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}
