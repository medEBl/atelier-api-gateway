package com.example.apigateway.config;

import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Configuration;

/**
 * Partie 3 - Question 3 : strategie Random appliquee UNIQUEMENT au service "candidat".
 * Les autres services (ex. "job") gardent la strategie par defaut (Round Robin).
 */
@Configuration
@LoadBalancerClient(name = "candidat", configuration = RandomLoadBalancerConfig.class)
public class CandidatLoadBalancerConfig {
}
