package in.kp.main.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class CustomFilter extends AbstractGatewayFilterFactory<CustomFilter.Config> {

    public CustomFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            //pre filter
            log.info(">>> INSIDE ORDER SERVICE CUSTOM FILTER PRE SECTION");
            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                //post filter
                log.info("INSIDE ORDER SERVICE CUSTOM FILTER POST SECTION >>>");
            }));
        };
    }

    public static class Config {

    }
}
