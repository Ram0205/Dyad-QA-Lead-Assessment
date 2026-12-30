
package com.dyad.qa.utils;

import java.security.SecureRandom;
import java.time.Instant;

public final class TestData {

    private static final SecureRandom RANDOM = new SecureRandom();

    private TestData() {}

    public static Customer newCustomer() {
        String suffix = String.valueOf(
                Instant.now().toEpochMilli() + RANDOM.nextInt(10000)
        );

        String password = "Qa!" + Long.toHexString(RANDOM.nextLong()) + "9";

        return new Customer(
                "QA",
                "Candidate",
                "qa.candidate." + suffix + "@example.com",
                password
        );
    }

    public record Customer(
            String firstName,
            String lastName,
            String email,
            String password
    ) {}
}
