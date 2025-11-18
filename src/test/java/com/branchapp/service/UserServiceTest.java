package com.branchapp.service;

import com.branchapp.model.User;
import com.branchapp.model.GithubRepo;
import com.branchapp.model.GithubUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    private UserService userService;
    @Mock
    private GithubApiService githubApiClient;

    @Autowired
    private ModelHelper modelHelper;

    @BeforeEach
    public void setUp() {
        userService = new UserService(githubApiClient);
    }

    @Test
    public void should_get_user() {

        // setup
        final String userName = "testuser";
        final GithubUser expectedUser = modelHelper.getTestUser(userName);
        final GithubRepo expectedRepo = modelHelper.getTestRepo(userName, userName);

        when(githubApiClient.getUser(userName)).thenReturn(expectedUser);
        when(githubApiClient.getRepos(userName)).thenReturn(Collections.singletonList(expectedRepo));

        // run test
        final User actualUser =  userService.getUser(userName);

        // verify
        verify(githubApiClient).getUser(userName);
        verify(githubApiClient).getRepos(userName);

        // was the user object populated correctly?
        assertEquals(expectedUser.login(), actualUser.user_name());
        assertEquals(expectedUser.name(), actualUser.display_name());
        assertEquals(expectedUser.avatar_url(), actualUser.avatar());
        assertEquals(expectedUser.location(), actualUser.geo_location());
        assertEquals(expectedUser.email(), actualUser.email());
        assertEquals(expectedUser.url(), actualUser.url());
        assertEquals(expectedUser.created_at(), actualUser.created_at());
        assertEquals(1, actualUser.repos().size());
        assertEquals(expectedRepo.name(), actualUser.repos().getFirst().name());
        assertEquals(expectedRepo.url(), actualUser.repos().getFirst().url());

    }


}
