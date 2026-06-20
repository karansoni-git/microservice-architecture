package in.kp.main.filter;

import in.kp.main.services.JwtServices;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

@Component
@Slf4j
public class AuthorizationFilter extends AbstractGatewayFilterFactory<AuthorizationFilter.Config> {
    private final JwtServices jwtServices;

    public AuthorizationFilter(JwtServices jwtServices) {
        super(Config.class);
        this.jwtServices = jwtServices;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            log.info("INSIDE AUTHORIZATION FILTER");
            if (!config.isEnabled) return chain.filter(exchange);

            String authorizationHeader = exchange.getRequest().getHeaders().getFirst("Authorization");

            if (authorizationHeader == null) {
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            String jwtToken = authorizationHeader.substring(7);

            Long userId = jwtServices.getUserIdFromJwtToken(jwtToken);

            ServerHttpRequest mutatedRequest = exchange.getRequest()
                    .mutate()
                    .header("X-User-Id", userId.toString())
                    .build();

            ServerWebExchange mutatedExchange = exchange.mutate().request(mutatedRequest).build();

            log.info("Header name : " + exchange.getRequest().getHeaders().getFirst("X-User-Id"));
            return chain.filter(mutatedExchange);
        };
    }

    @Data
    public static class Config {
        private boolean isEnabled;
    }
}
