package com.branchapp.service.github.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/*
Bean representing the response from the github repos endpoint. That endpoint is documented here:
https://docs.github.com/en/rest/repos/repos?apiVersion=2022-11-28#list-repositories-for-a-user
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GithubRepo {

    private String name;
    private String url;

}
