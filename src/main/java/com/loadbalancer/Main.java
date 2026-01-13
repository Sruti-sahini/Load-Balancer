package com.loadbalancer;

import com.loadbalancer.core.LoadBalancer;
import com.loadbalancer.server.LBRequestServer;
import com.loadbalancer.service.HealthChecker;
import com.loadbalancer.service.HealthMonitor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@Slf4j
@SpringBootApplication
public class Main implements CommandLineRunner{

    private final LoadBalancer loadBalancer;
    private final HealthChecker healthChecker;

    public Main(LoadBalancer loadBalancer, HealthChecker healthChecker) {
        this.loadBalancer = loadBalancer;
        this.healthChecker = healthChecker;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {
        new Thread(new HealthMonitor(loadBalancer, healthChecker), "HealthMonitor-Thread").start();
        try {
            log.info("Starting Load Balancer server...");
            LBRequestServer lbRequestServer = new LBRequestServer(8080, loadBalancer);
            lbRequestServer.start();
        } catch (IOException e) {
            log.error("Failed to start Load Balancer server", e);
        }
    }
}
