package com.branchapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/*
Record representing the response from the github repos endpoint. That endpoint is documented here:
https://docs.github.com/en/rest/repos/repos?apiVersion=2022-11-28#list-repositories-for-a-user
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record GithubRepo (String name, String url){}
