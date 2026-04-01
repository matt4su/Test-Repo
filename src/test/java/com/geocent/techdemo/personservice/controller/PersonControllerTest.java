package com.geocent.techdemo.personservice.controller;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.geocent.techdemo.commons.dto.PersonDto;
import com.geocent.techdemo.commons.dto.RoleDto;

import java.nio.charset.StandardCharsets;

import jakarta.transaction.Transactional;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;

@RunWith(SpringRunner.class)
@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class PersonControllerTest {

    private final MediaType contentType = new MediaType(MediaType.APPLICATION_JSON.getType(), "hal+json",
            StandardCharsets.UTF_8);

    @Autowired
    PersonController personController;

    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Before
    public void setup() throws Exception {
        this.mockMvc = webAppContextSetup(webApplicationContext).build();
    }

    @Test
    public void testNullSignUp() throws Exception {
        PersonDto testP = personController.signUp(null);
        assertNull(testP);
    }

    @Test
    public void testASignUp() throws Exception {
        String p = "{\n  \"firstName\" : \"Test\",\n  \"lastName\" : \"Ladner\",\n  \"email\" : \"test.user@test.com\",\n  \"password\" : \"password\",\n  \"username\" : \"tuser1\"\n}";
        this.mockMvc.perform(post("/users/api/persons/sign-up").contentType(contentType).content(p))
                .andExpect(status().isOk());
    }

    @Test
    public void testSignUpNoRole() throws Exception {
        PersonDto testPerson = PersonDto.builder().firstName("Test").lastName("Ladner").email("test.user@test.com")
                .username("tuser1").build();
        testPerson.setPassword("password");
        RoleDto role = new RoleDto();
        testPerson.setRole(role);
        ObjectMapper om = new ObjectMapper();
        String p = om.writeValueAsString(testPerson);
        this.mockMvc.perform(post("/users/api/persons/sign-up").contentType(contentType).content(p))
                .andExpect(status().isOk());
    }

    @Test
    public void testBLogin() throws Exception {
        String p1 = "{\n  \"firstName\" : \"Test\",\n  \"lastName\" : \"Ladner\",\n  \"email\" : \"test.user@test.com\",\n  \"password\" : \"password\",\n  \"username\" : \"tuser2\"\n}";
        this.mockMvc.perform(post("/users/api/persons/sign-up").contentType(contentType).content(p1))
                .andExpect(status().isOk());
        this.mockMvc.perform(post("/login").contentType(contentType).content(p1));
    }

    @Test
    public void testCLogin() throws Exception {
        this.mockMvc.perform(get("/users/api/data/persons/"));
    }

    @Test
    public void testSignUpWithRole() throws Exception {
        String p = "{\n  \"firstName\" : \"Test\",\n  \"lastName\" : \"Ladner\",\n  \"email\" : \"test.user@test.com\",\n  \"password\" : \"password\",\n  \"username\" : \"tuser3\",\n \"role\" : {\n \"roleName\" : \"Administrator\"\n}\n}";
        this.mockMvc.perform(post("/users/api/persons/sign-up").contentType(contentType).content(p))
                .andExpect(status().isOk());
    }

    @Test
    public void testFindByUsername() throws Exception {
        this.mockMvc.perform(
                get("/users/api/data/persons/search/findByUsernameIgnoreCase?username=admin").contentType(contentType))
                .andExpect(status().isOk());
    }

    @Test
    public void testUpdateUser_NullId() {
        PersonDto person = PersonDto.builder().firstName("first").lastName("last").email("email").username("username")
                .build();
        PersonDto ret = personController.updateUser(null, person);
        assertNull(ret);
    }

    @Test
    public void testUpdateUser() {
        PersonDto person = PersonDto.builder().firstName("first").lastName("last").email("email").username("username")
                .build();
        person.setId(1L);
        person.setActive(Boolean.TRUE);
        person.setPassword("password");
        RoleDto role = new RoleDto();
        role.setDescription("Some Descrption");
        role.setRoleName("Administrator");
        person.setRole(role);
        PersonDto ret = personController.updateUser(1L, person);
        assertNotNull(ret);
    }

    @Test
    public void testUpdateUserRoleEntityButNoRoleName() throws Exception {
        PersonDto testPerson = PersonDto.builder().firstName("Test").lastName("Ladner").email("test.user@test.com")
                .username("tuser1").build();
        testPerson.setPassword("password");
        RoleDto role = new RoleDto();
        testPerson.setRole(role);
        PersonDto p2 = personController.updateUser(1L, testPerson);
        assertNotNull(p2);
    }

    @Test
    public void testUpdateUserEmptyPassword() throws Exception {
        String emptyString = "";
        PersonDto testPerson = PersonDto.builder().firstName("Test").lastName("Ladner").email("test.user@test.com")
                .username("tuser1").build();
        testPerson.setPassword(emptyString);
        PersonDto p2 = personController.updateUser(1L, testPerson);
        assertNotEquals(emptyString, p2.getPassword());
    }

    @Test
    public void testUpdateUserEmptyPassword2() throws Exception {
        String nullPassword = null;
        PersonDto testPerson = PersonDto.builder().firstName("Test").lastName("Ladner").email("test.user@test.com")
                .username("tuser1").build();
        testPerson.setPassword(nullPassword);
        PersonDto p2 = personController.updateUser(1L, testPerson);
        assertNotNull(p2.getPassword());
    }

    @Test
    public void testUpdateUserNoRoleEntity() throws Exception {
        PersonDto testPerson = PersonDto.builder().firstName("Test").lastName("Ladner").email("test.user@test.com")
                .username("tuser1").build();
        testPerson.setPassword("password");
        PersonDto p2 = personController.updateUser(1L, testPerson);
        assertNotNull(p2);
    }

    @Test
    public void testUpdateUserNotFound() {
        PersonDto person = PersonDto.builder().firstName("first").lastName("last").email("email").username("username")
                .build();
        person.setId(99L);
        person.setActive(Boolean.TRUE);
        person.setPassword("password");
        RoleDto role = new RoleDto();
        role.setDescription("Some Descrption");
        role.setRoleName("Administrator");
        person.setRole(role);
        PersonDto ret = personController.updateUser(99L, person);
        assertNull(ret);
    }

    @Test
    public void testExist() throws Exception {
        Boolean ret = personController.exists("admin");
        assertTrue(ret);
    }

    @Test
    public void testNotExist() throws Exception {
        Boolean ret = personController.exists("testfake");
        assertFalse(ret);
    }

    @Test
    public void testExist_Null_Username() throws Exception {
        Boolean ret = personController.exists(null);
        assertFalse(ret);
    }

}
