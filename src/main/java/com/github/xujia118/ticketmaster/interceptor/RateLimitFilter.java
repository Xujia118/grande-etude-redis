package com.github.xujia118.ticketmaster.interceptor;

import com.github.xujia118.ticketmaster.config.RateLimitConstants;
import com.github.xujia118.ticketmaster.model.User;
import com.github.xujia118.ticketmaster.model.UserTier;
import com.github.xujia118.ticketmaster.repository.UserRepository;
import com.github.xujia118.ticketmaster.service.RateLimiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class RateLimitFilter implements WebFilter {

    private final RateLimiterService rateLimiterService;
    private final UserRepository userRepository;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String userName = exchange.getRequest().getHeaders().getFirst("X-User-Name");

        if (userName == null) return stop(exchange, HttpStatus.UNAUTHORIZED);

        return userRepository.findAll()
                .filter(u -> u.name().equalsIgnoreCase(userName))
                .next()
                .flatMap(user -> {
                    // Determine limits based on the User's tier
                    UserTier tier = user.isPremium() ? UserTier.PREMIUM : UserTier.STANDARD;
                    String redisKey = RateLimitConstants.formatUserKey(user.id());

                    return rateLimiterService.isAllowed(redisKey, tier.getCapacity(), tier.getLeakRate());
                })
                .defaultIfEmpty(false) // Block if user not found in repo
                .flatMap(allowed -> allowed ? chain.filter(exchange) : stop(exchange, HttpStatus.TOO_MANY_REQUESTS));
    }

    private Mono<User> resolveUser(String name) {
        if (name == null) return Mono.empty();
        return userRepository.findAll()
                .filter(u -> u.name().equalsIgnoreCase(name))
                .next();
    }

    private Mono<Void> stop(ServerWebExchange exchange, HttpStatus status) {
        exchange.getResponse().setStatusCode(status);
        return exchange.getResponse().setComplete();
    }
}