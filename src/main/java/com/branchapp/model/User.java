package com.branchapp.model;

import lombok.Data;

import java.util.List;

@Data
public class User {

    private String user_name;
    private String display_name;
    private String avatar;
    private String geo_location;
    private String email;
    public String url;
    public String created_at;
    public List<Repo> repos;

}
