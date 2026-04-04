package com.github.xujia118.ticketmaster.model;

import lombok.Getter;

@Getter
public enum UserTier {
    STANDARD(1, 0.4),   // 1 burst, 2 req / 5 sec
    PREMIUM(5, 2.0),    // 5 burst, 10 req / 5 sec
    SYSTEM_WIDE(10, 10.0); // Global protection

    private final int capacity;
    private final double leakRate;

    UserTier(int capacity, double leakRate) {
        this.capacity = capacity;
        this.leakRate = leakRate;
    }
}