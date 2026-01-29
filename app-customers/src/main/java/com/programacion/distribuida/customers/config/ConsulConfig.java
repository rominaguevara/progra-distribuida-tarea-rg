package com.programacion.distribuida.customers.config;

import org.springframework.cloud.consul.serviceregistry.ConsulRegistration;
import org.springframework.cloud.consul.serviceregistry.ConsulRegistrationCustomizer;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConsulConfig {

    public ConsulRegistrationCustomizer customizer() {
        return registration -> {
            var tags = registration.getService().getTags();

            tags.add("traefik.enable=true");
            tags.add("traefik.http.routers.books.rule=PathPrefix(`/app-books`)");
            tags.add("traefik.http.middlewares.books-stripprefix.stripPrefix.prefixes=/app-books");
            tags.add("traefik.http.routers.books.middlewares=books-stripprefix");

        };
    }
}

