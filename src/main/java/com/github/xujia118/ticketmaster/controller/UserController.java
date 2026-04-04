package com.github.xujia118.ticketmaster.controller;

import com.github.xujia118.ticketmaster.model.User;
import com.github.xujia118.ticketmaster.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    @GetMapping
    public Flux<User> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    public Mono<User> getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @PostMapping
    public Mono<User> saveUser(@RequestBody User user) {
        return userService.saveUser(user);
    }
}
