package com.branchapp.service;

import com.branchapp.model.Repo;
import com.branchapp.model.User;
import com.branchapp.model.GithubRepo;
import com.branchapp.model.GithubUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    public User getUser(final String username) {

        final GithubUser githubUser = githubApiClient.getUser(username);
        final List<GithubRepo> githubRepos = githubApiClient.getRepos(username);
        final List<Repo> repos = new ArrayList<>();
        githubRepos.forEach(repo -> {
            repos.add(new Repo(repo.name(), repo.url()));
        });

        return new User(
                githubUser.login(),
                githubUser.name(),
                githubUser.avatar_url(),
                githubUser.location(),
                githubUser.email(),
                githubUser.url(),
                githubUser.created_at(),
                repos
        );
    }

}
