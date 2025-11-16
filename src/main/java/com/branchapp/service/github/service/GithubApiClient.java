package com.branchapp.service.github.service;

import com.branchapp.service.github.domain.GithubRepo;
import com.branchapp.service.github.domain.GithubUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;


@Slf4j
@Service
public class GithubApiClient {

    private final RestClient restClient;
    private final String usersUrl;

    @Autowired
    public GithubApiClient(
            @Value("${github.users.endpoint}") final String usersUrl,
            final RestClient restClient
    ) {
        this.usersUrl = usersUrl;
        this.restClient = restClient;
    }

    public GithubUser getUser(String username) {
        final String url = this.usersUrl + username;
        final GithubUser user =  restClient
                .get()
                .uri(url)
                .retrieve()
                .body(GithubUser.class);



        return user;


    }

    public List<GithubRepo> getRepos(String username) {

        final ParameterizedTypeReference<List<GithubRepo>> repoListResponseType = new ParameterizedTypeReference<List<GithubRepo>>() {};

        final List<GithubRepo> repoList = restClient
                .get()
                .uri(usersUrl + username + "/repos")
                .retrieve()
                .body(repoListResponseType);

        return repoList;
    }

}
