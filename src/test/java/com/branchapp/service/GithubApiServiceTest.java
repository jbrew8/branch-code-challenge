package com.branchapp.service;

import com.branchapp.config.CacheConfig;
import com.branchapp.config.RestConfig;
import com.branchapp.model.GithubRepo;
import com.branchapp.model.GithubUser;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@RestClientTest(GithubApiService.class)
@Import({RestConfig.class, CacheConfig.class, ModelHelper.class})
public class GithubApiServiceTest {

    @Autowired
    private GithubApiService githubApiService;

    @Autowired
    private MockRestServiceServer server;

    @Autowired
    private CacheManager cacheManager;

    @Value("${github.baseUrl}")
    private String baseUrl;
    @Value("${github.users.endpoint}")
    private String usersEndpoint;
    @Value("${github.repos.endpoint}")
    private String reposEndpoint;
    @Value("${github.cache.user}")
    private String userCacheName;
    @Value("${github.cache.repo}")
    private String repoCacheName;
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

        // verify that response was cached
        final GithubUser cachedUser = (GithubUser) cacheManager.getCache(userCacheName).get(testUser).get();
        assertEquals(expectedUser, cachedUser);

    }

    @Test
    public void should_get_repo() throws Exception {

        // setup
        final String testUser = "test-user";
        final String serviceUrl = baseUrl + usersEndpoint + "/" + testUser + reposEndpoint;
        final GithubRepo expectedRepo1 = modelHelper.getTestRepo(testUser, "repo1");
        final GithubRepo expectedRepo2 = modelHelper.getTestRepo(testUser, "repo2");
        final String response = objectMapper.writeValueAsString(List.of(expectedRepo1, expectedRepo2));
        this.server
                .expect(requestTo(serviceUrl))
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        // run test
        final List<GithubRepo> actualRepos = this.githubApiService.getRepos(testUser);

        // verify
        assertEquals(expectedRepo1, actualRepos.get(0));
        assertEquals(expectedRepo2, actualRepos.get(1));

        // verify that response was cached
        final GithubRepo actualRepo1 = ((List<GithubRepo>) cacheManager.getCache(repoCacheName).get(testUser).get()).get(0);
        final GithubRepo actualRepo2 = ((List<GithubRepo>) cacheManager.getCache(repoCacheName).get(testUser).get()).get(1);
        assertEquals(expectedRepo1, actualRepo1);
        assertEquals(expectedRepo2, actualRepo2);
    }
}
