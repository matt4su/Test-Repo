package com.geocent.techdemo.personservice.domain;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "inlineRole", types = { Person.class })
public interface InlineRole {

    Long getId();

    String getFirstName();

    String getLastName();

    String getEmail();

    String getUsername();

    Role getRole();

    Boolean getActive();
}
