package io.github.egorshramko.externalservice.config;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = {"io.github.egorshramko.externalservice.repository"})
public class JpaConfig {
}
