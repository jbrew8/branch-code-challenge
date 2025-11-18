package com.branchapp.service;

import com.branchapp.model.GithubRepo;
import com.branchapp.model.GithubUser;
import org.springframework.stereotype.Component;

@Component
public class ModelHelper {

    public GithubUser getTestUser(final String username) {
        return new GithubUser(
                0,
                username,
                "Full User Name",
                "avatar-url",
                "somewhere",
                "http://www.whatever.com",
                "user@domain.com",
                "2025-01-01T00:00:00Z"
        );

    }

    public GithubRepo getTestRepo(final String username, final String repoName) {
        return new GithubRepo(
                username,
                "https://api.github.com/repos/" + username +"/" + repoName
        );
    }

}
