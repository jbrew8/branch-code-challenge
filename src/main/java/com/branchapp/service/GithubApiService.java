package com.branchapp.service;

import com.branchapp.model.GithubRepo;
import com.branchapp.model.GithubUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

/**
 * Service class to handle fetching data from Github api
 */
@Slf4j
@Service
public class GithubApiService {

    private final RestClient restClient;
    private final String usersUrl;

    @Autowired
    public GithubApiService(
            @Value("${github.users.endpoint}") final String usersUrl,
            final RestClient restClient
    ) {
        this.usersUrl = usersUrl;
        this.restClient = restClient;
    }

    @Cacheable(value = "githubUser", key = "#username" )
    public GithubUser getUser(String username) {
        log.info("calling github API for info on user {}", username);
        final String url = this.usersUrl + "/" + username;
        final GithubUser user =  restClient
                .get()
                .uri(url)
                .retrieve()
                .body(GithubUser.class);

        return user;

    }

    @Cacheable(value = "githubRepo", key = "#username")
    public List<GithubRepo> getRepos(String username) {

        log.info("calling github API for repos owned by user {}", username);
        final String repoUrl = usersUrl + "/" + username + "/repos";
        final ParameterizedTypeReference<List<GithubRepo>> repoListResponseType = new ParameterizedTypeReference<List<GithubRepo>>() {};

        final List<GithubRepo> repoList = restClient
                .get()
                .uri(repoUrl)
                .retrieve()
                .body(repoListResponseType);

        return repoList;
    }

}
