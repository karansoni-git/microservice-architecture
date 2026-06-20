package in.kp.main.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class GlobalFilterTesting implements GlobalFilter, Ordered {


    @Override
    public int getOrder() {
        return Integer.MIN_VALUE;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //pre filter
        log.info(">>> INSIDE GLOBAL FILTER PRE SECTION");
        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            //post filter
            log.info("INSIDE GLOBAL FILTER POST SECTION >>>");
        }));
    }

}
