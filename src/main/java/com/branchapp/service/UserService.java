package com.branchapp.service;

import com.branchapp.model.Repo;
import com.branchapp.model.User;
import com.branchapp.model.GithubRepo;
import com.branchapp.model.GithubUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class UserService {

    private final GithubApiService githubApiClient;

    @Autowired
    public UserService(final GithubApiService githubApiClient) {
        this.githubApiClient = githubApiClient;
    }

    public User getUser(final String username) throws Exception {

        final GithubUser githubUser;
        final List<GithubRepo> githubRepos;

        try {
            githubUser = githubApiClient.getUser(username);
            githubRepos = githubApiClient.getRepos(username);
        } catch (HttpClientErrorException e) {
            log.error("Error calling github API for info on user {}", username, e);
            throw new ResponseStatusException(e.getStatusCode(), "Error fetching data for user " + username);
        } catch (RuntimeException e) {
            log.error("Error fetching user {}", username, e);
            throw e;
        }

        final List<Repo> repos = new ArrayList<>();
        githubRepos.forEach(repo -> {
            repos.add(new Repo(repo.name(), repo.url()));
        });

        final User user = new User(
                githubUser.login(),
                githubUser.name(),
                githubUser.avatar_url(),
                githubUser.location(),
                githubUser.email(),
                githubUser.url(),
                githubUser.created_at(),
                repos
        );
        log.info("Data fetched for user {} {}:", username, user.toString());

        return user;
    }

}
