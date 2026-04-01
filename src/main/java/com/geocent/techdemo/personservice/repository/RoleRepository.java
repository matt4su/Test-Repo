package com.geocent.techdemo.personservice.repository;

import com.geocent.techdemo.personservice.domain.Role;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface RoleRepository extends CrudRepository<Role, Long> {

    /**
     * Exposes API /api/data/persons/search/findByLastName?role={value}
     *
     * @param role role to search for
     * @return
     */
    Role findByRoleName(@Param("role") String role);

}