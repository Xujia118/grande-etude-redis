package com.github.xujia118.ticketmaster.config;

public class RateLimitConstants {
    public static final String USER_PREFIX = "rate_limit:user:";

    public static String formatUserKey(Long userId) {
        return USER_PREFIX + userId;
    }
}
