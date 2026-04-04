package com.github.xujia118.ticketmaster.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class RateLimiterService {

    private final ReactiveStringRedisTemplate redisTemplate;
    private final DefaultRedisScript<Long> script;

    public Mono<Boolean> isAllowed(String key, int capacity, double leakRate) {
        String now = String.valueOf(System.currentTimeMillis());
        return redisTemplate.execute(
                        script,
                        Collections.singletonList(key),
                        Arrays.asList(String.valueOf(capacity), String.valueOf(leakRate), now)
                ).next() // Get the first element from the Flux
                .map(result -> result != null && result == 1);
    }
}
