package com.geocent.techdemo.personservice.repository;

import com.geocent.techdemo.personservice.domain.InlineRole;
import com.geocent.techdemo.personservice.domain.Person;

import org.springframework.data.repository.CrudRepository;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.ApiOperation;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

//@Api(tags = "Persons")
@RepositoryRestResource(path = "persons", excerptProjection = InlineRole.class)
public interface PersonRepository extends CrudRepository<Person, Long> {

    /**
     * Exposes API /api/data/persons/search/findByUsernameIgnoreCase?name={value}
     *
     * @param username username to search for
     * @return
     */
    //@ApiOperation(value = "Returns a person by usernameId.")
    Person findByUsernameIgnoreCase(@Param("username") String username);
}
