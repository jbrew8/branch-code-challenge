package com.branchapp.service;

import com.branchapp.config.RestConfig;
import com.branchapp.model.GithubRepo;
import com.branchapp.model.GithubUser;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@RestClientTest(GithubApiService.class)
@Import({RestConfig.class, ModelHelper.class})
public class GithubApiServiceTest {

    @Autowired
    private GithubApiService githubApiService;

    @Autowired
    private MockRestServiceServer server;

    @Value("${github.baseUrl}")
    private String baseUrl;
    @Value("${github.users.endpoint}")
    private String usersEndpoint;
    @Value("${github.repos.endpoint}")
    private String reposEndpoint;
    @Autowired
    private ModelHelper modelHelper;
    @Autowired
    private ObjectMapper objectMapper;



    @Test
    public void should_get_user() throws Exception {

        // setup
        final String testUser = "test-user";
        final String serviceUrl = baseUrl + usersEndpoint + "/" + testUser;
        final GithubUser expectedUser = modelHelper.getTestUser(testUser);
        final String response = objectMapper.writeValueAsString(expectedUser);
        this.server
                .expect(requestTo(serviceUrl))
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        // run test
        final GithubUser actualUser = this.githubApiService.getUser(testUser);

        // verify
        assertEquals(expectedUser, actualUser);
    }

    @Test
    public void should_get_repo() throws Exception {

        // setup
        final String testUser = "test-user";
        final String serviceUrl = baseUrl + usersEndpoint + "/" + testUser + reposEndpoint;
        final GithubRepo expectedRepo = modelHelper.getTestRepo(testUser);
        final String response = objectMapper.writeValueAsString(Collections.singletonList(expectedRepo));
        this.server
                .expect(requestTo(serviceUrl))
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        // run test
        final List<GithubRepo> actualRepos = this.githubApiService.getRepos(testUser);

        // verify
        assertEquals(expectedRepo, actualRepos.getFirst());
    }
}
