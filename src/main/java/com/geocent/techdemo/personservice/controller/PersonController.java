package com.geocent.techdemo.personservice.controller;

import com.geocent.techdemo.commons.dto.PersonDto;
import com.geocent.techdemo.personservice.domain.Person;
import com.geocent.techdemo.personservice.domain.Role;
import com.geocent.techdemo.personservice.repository.PersonRepository;
import com.geocent.techdemo.personservice.repository.RoleRepository;

import java.util.Optional;

import javax.validation.Valid;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@ControllerAdvice
@RestController
public class PersonController extends BaseController {

    @Autowired
    private ModelMapper modelMapper;

    Logger logger = LoggerFactory.getLogger(PersonController.class);
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private RoleRepository roleRepository;
//    @Autowired
//    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @RequestMapping(value = "/persons/sign-up", method = RequestMethod.POST)
    public @ResponseBody PersonDto signUp(@Valid @RequestBody PersonDto personDto) {
        Person person = convertToEntity(personDto);
        if (person != null) {
            Role role = null;

            if (person.getRole() != null && person.getRole().getRoleName() != null) {
                role = roleRepository.findByRoleName(person.getRole().getRoleName());
            }

            if (role == null) {
                role = roleRepository.findByRoleName("ReadOnly");
            }

            person.setRole(role);
//            person.setPassword(bCryptPasswordEncoder.encode(person.getPassword()));
            //person = personRepository.save(person);
        }
        return convertToDto(person);
    }

    @PutMapping(value = "/persons/{id}")
    public @ResponseBody PersonDto updateUser(@PathVariable Long id, @RequestBody PersonDto newPerson) {
        Person person = null;
        if (id != null) {
            Optional<Person> p = personRepository.findById(id);
            if (p.isPresent()) {
                person = p.get();
            } else {
                return null;
            }
            logger.debug("updating user with ID: {}", person.getId());
            person.setActive(newPerson.getActive());
            person.setEmail(newPerson.getEmail());
            person.setFirstName(newPerson.getFirstName());
            person.setLastName(newPerson.getLastName());
            person.setUsername(newPerson.getUsername());
            Role role = null;

            if (newPerson.getRole() != null && newPerson.getRole().getRoleName() != null) {
                role = roleRepository.findByRoleName(newPerson.getRole().getRoleName());
                person.setRole(role);
            }

            if (newPerson.getPassword() != null && !newPerson.getPassword().isEmpty()) {
                logger.debug("password change detected for User ID: {}", person.getId());
//                person.setPassword(bCryptPasswordEncoder.encode(newPerson.getPassword()));
            }
            //person = personRepository.save(person);

        }
        return convertToDto(person);
    }

    @RequestMapping(value = "/persons/exists", method = RequestMethod.POST)
    public @ResponseBody Boolean exists(@RequestBody String username) {
        if (username != null) {
            Person person = personRepository.findByUsernameIgnoreCase(username);

            if (person != null) {
                logger.debug("Username: {}, is Active: {}", username, person.getActive());
                return Boolean.TRUE.equals(person.getActive());
            } else {
                logger.debug("Username: {} not found", username);
            }
        }

        return false;
    }

    private Person convertToEntity(PersonDto personDto) {
        if (personDto != null) {
            return modelMapper.map(personDto, Person.class);
        }
        return null;
    }

    private PersonDto convertToDto(Person person) {
        if (person != null) {
            return modelMapper.map(person, PersonDto.class);
        }
        return null;
    }
}
