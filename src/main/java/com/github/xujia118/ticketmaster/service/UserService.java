package com.github.xujia118.ticketmaster.service;

import com.github.xujia118.ticketmaster.model.User;
import com.github.xujia118.ticketmaster.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Flux<User> getUsers() {
        return userRepository.findAll();
    }

    public Mono<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    public Mono<User> saveUser(User user) {
        if (user.id() == null) return Mono.error(new IllegalArgumentException("User id is required"));
        return userRepository.save(user);
    }
}
