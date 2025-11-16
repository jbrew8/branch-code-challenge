package com.branchapp.model;

import java.util.List;

public record User(
        String user_name,
        String display_name,
        String avatar,
        String geo_location,
        String email,
        String url,
        String created_at,
        List<Repo> repos
){}
