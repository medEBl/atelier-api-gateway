package com.example.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

// Partie 1 : enregistrement de la Gateway aupres d'Eureka
@SpringBootApplication
@EnableDiscoveryClient
public class ApigatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApigatewayApplication.class, args);
    }

    /*
     * Partie 2 - Methode 1 : configuration STATIQUE (sans Eureka).
     * La Gateway pointe directement vers l'adresse du microservice.
     * Pour la tester : commentez le bean dynamique ci-dessous et decommentez celui-ci.
     *
    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("Candidat", r -> r.path("/candidat/**")
                        .filters(f -> f.rewritePath("/candidat(?<seg>/?.*)", "/api/candidats${seg}"))
                        .uri("http://localhost:8081"))
                .route("Job", r -> r.path("/jobs/**")
                        .filters(f -> f.rewritePath("/jobs(?<seg>/?.*)", "/api/jobs${seg}"))
                        .uri("http://localhost:8082"))
                .build();
    }
    */

    // Partie 3 - Methode 1 : configuration DYNAMIQUE (via Eureka + load balancing "lb://")
    // "candidat" et "job" = valeur de spring.application.name de chaque microservice.
    // rewritePath : /candidat/hello -> /api/candidats/hello (chemin reel des controleurs).
    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("Candidat", r -> r.path("/candidat/**")
                        .filters(f -> f.rewritePath("/candidat(?<seg>/?.*)", "/api/candidats${seg}"))
                        .uri("lb://candidat"))
                .route("Job", r -> r.path("/jobs/**")
                        .filters(f -> f.rewritePath("/jobs(?<seg>/?.*)", "/api/jobs${seg}"))
                        .uri("lb://job"))
                .build();
    }
}
