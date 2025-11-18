package com.branchapp.controller;

import com.branchapp.model.Repo;
import com.branchapp.model.User;
import com.branchapp.service.UserService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    private UserController userController;

    @Mock
    private UserService userService;

    @BeforeEach
    public void beforeAll() {
        this.userController = new UserController(userService);
    }

    /**
     * verify that user controller will:
     *   - call the user service
     *   - return a user object
     */

    @Test
    public void should_call_user_service() throws Exception {

        // setup
        final String testUserName = "testuser";
        final User expected = new User(
                testUserName,
                "display_name",
                "avatar",
                "geo_location",
                "email",
                "url",
                "created_at",
                Collections.emptyList()
        );

        when(userService.getUser(anyString())).thenReturn(expected);

        // run test
        final User actual = userController.getUser(testUserName).getBody();

        // verify
        verify(userService).getUser(testUserName);
        assertEquals(expected,actual, "User controller did nor return expected user");

    }


}
