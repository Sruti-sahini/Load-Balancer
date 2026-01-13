package com.loadbalancer.config;

import com.loadbalancer.core.LoadBalancer;
import com.loadbalancer.model.BackendServer;
import com.loadbalancer.service.HealthChecker;
import com.loadbalancer.strategy.HealthAwareStrategy;
import com.loadbalancer.strategy.loadbalancer.LoadBalancingStrategy;
import com.loadbalancer.strategy.loadbalancer.WeightedRoundRobinStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class LoadBalancerConfig {

    @Bean
    public LoadBalancer loadBalancer() {
        List<BackendServer> servers = List.of(
                BackendServer.builder().host("localhost").port(20001).weight(2).healthy(true).build(),
                BackendServer.builder().host("localhost").port(20002).weight(3).healthy(true).build(),
                BackendServer.builder().host("localhost").port(20003).weight(5).healthy(true).build()
        );
        LoadBalancingStrategy strategy = new HealthAwareStrategy(new WeightedRoundRobinStrategy());
        return new LoadBalancer(servers, strategy);
    }

    @Bean
    public HealthChecker healthChecker() {
        return new HealthChecker();
    }
}
