package com.ekart.api_gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import org.springframework.cloud.gateway.filter.GlobalFilter;

@Component
public class LoggingFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        System.out.println("➡️ Incoming Request: " + exchange.getRequest().getMethod()
                + " " + exchange.getRequest().getURI());

        return chain.filter(exchange).then(
                Mono.fromRunnable(() -> {
                    System.out.println("⬅️ Response Status: " + exchange.getResponse().getStatusCode());
                })
        );
    }
}