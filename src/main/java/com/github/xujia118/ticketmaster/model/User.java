package com.github.xujia118.ticketmaster.model;


public record User(Long id, String name, String email, boolean isPremium) {
    public User(Long id, String name, String email) {
        this(id, name, email, false);
    }
}
