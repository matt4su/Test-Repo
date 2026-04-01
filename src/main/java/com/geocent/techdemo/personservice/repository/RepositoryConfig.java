package com.geocent.techdemo.personservice.repository;

import com.geocent.techdemo.personservice.domain.Person;
import com.geocent.techdemo.personservice.domain.Role;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class RepositoryConfig implements RepositoryRestConfigurer {

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        config.exposeIdsFor(Person.class);
        config.exposeIdsFor(Role.class);
    }
}
