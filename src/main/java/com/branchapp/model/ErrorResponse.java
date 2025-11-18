package com.branchapp.model;

import org.springframework.http.HttpStatusCode;

public record ErrorResponse(HttpStatusCode status, String message) {
}
