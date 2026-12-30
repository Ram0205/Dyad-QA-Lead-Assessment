package com.dyad.qa.config;

public final class Config {
    private Config() {}
    public static String baseUrl() {
        return System.getProperty("baseUrl", System.getenv().getOrDefault(
                "BASE_URL", "https://demowebshop.tricentis.com"));
    }
    public static String browser() {
        return System.getProperty("browser", "chrome").toLowerCase();
    }
    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }
    public static int timeoutSeconds() {
        return Integer.parseInt(System.getProperty("timeout", "15"));
    }
}
