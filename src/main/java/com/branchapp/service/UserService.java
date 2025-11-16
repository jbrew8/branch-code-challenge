package com.branchapp.service;

import com.branchapp.model.Repo;
import com.branchapp.model.User;
import com.branchapp.service.github.domain.GithubRepo;
import com.branchapp.service.github.domain.GithubUser;
import com.branchapp.service.github.service.GithubApiClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class UserService {

    private final GithubApiClient githubApiClient;

    @Autowired
    public UserService(final GithubApiClient githubApiClient) {
        this.githubApiClient = githubApiClient;
    }

    public User getUser(final String username) {

        final GithubUser githubUser = githubApiClient.getUser(username);
        final List<GithubRepo> githubRepos = githubApiClient.getRepos(username);
        final List<Repo> repos = new ArrayList<>();
        githubRepos.forEach(repo -> {
            repos.add(new Repo(repo.getName(), repo.getUrl()));
        });

        final User user = new User();
        user.setUser_name(githubUser.getName());
        user.setDisplay_name(githubUser.getName());
        user.setAvatar(githubUser.getAvatar_url());
        user.setGeo_location(githubUser.getLocation());
        user.setEmail(githubUser.getEmail());
        user.setUrl(githubUser.getUrl());
        user.setCreated_at(githubUser.getCreated_at());
        user.setRepos(repos);

        return user;
    }

}
