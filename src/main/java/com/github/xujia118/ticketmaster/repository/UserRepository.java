package com.github.xujia118.ticketmaster.repository;

import com.github.xujia118.ticketmaster.model.User;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {
    private final Map<Long, User> users = new ConcurrentHashMap<>();

    public UserRepository() {
        saveSync(new User(101L, "Julian Vance", "j.vance@provider.net"));
        saveSync(new User(102L, "Helena Smith", "hsmith92@webmail.com"));
        saveSync(new User(103L, "Kaito Tanaka", "kaito.t@service.jp"));
        saveSync(new User(104L, "Elena Rodriguez", "elena.rod@domain.com"));
        saveSync(new User(105L, "Marcus Thorne", "m.thorne@techcorp.com"));
        saveSync(new User(106L, "Sara Lund", "slund_88@nordic.se"));
        saveSync(new User(107L, "Arjun Mehta", "arjun.m@indiamail.in"));
        saveSync(new User(108L, "Chloe Dubois", "chloe.d@parismail.fr"));
        saveSync(new User(109L, "Oliver Grant", "ogrant@freemail.org"));
        saveSync(new User(110L, "Maya Williams", "maya.w@connect.com"));
        saveSync(new User(111L, "Jia Xu", "jia.xu@gmail.com", true));
    }

    private void saveSync(User user) {
        if (user != null && user.id() != null) {
            users.put(user.id(), user);
        }
    }

    public Flux<User> findAll() {
        return Flux.fromIterable(users.values());
    }

    public Mono<User> findById(Long id) {
        return Mono.justOrEmpty(users.get(id));
    }

    public Mono<User> save(User user) {
        users.put(user.id(), user);
        return Mono.just(user);
    }
}
