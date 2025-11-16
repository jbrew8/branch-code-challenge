package com.branchapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/*
Record representing response from the github users endpoint, which is documented here:

https://docs.github.com/en/rest/users/users?apiVersion=2022-11-28&versionId=free-pro-team%40latest&productId=rest&category=users&subcategory=users&search-overlay-input=where+is+the+documentation+for+the+users%2FUSERNAME%2Frepos+endpoint&search-overlay-ask-ai=true#get-a-user

 Note that any field returned by the api but not needed for our purposes is ignored

 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record GithubUser(
   int id,
   String login,
   String name,
   String avatar_url,
   String location,
   String url,
   String email,
   String created_at
){}
