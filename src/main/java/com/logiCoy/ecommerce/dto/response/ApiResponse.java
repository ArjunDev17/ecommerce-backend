package com.logiCoy.ecommerce.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Standard API response wrapper used across controllers.
 * Contains: success flag, message, data, and debug info when needed.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private boolean success;    // whether operation succeeded
    private String message;     // user-friendly message
    private T data;             // payload if any
    private String debug;       // debug info (populated in non-prod)

    public ApiResponse() {}

    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, "success", data);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }

    // getters and setters omitted for brevity (generate via IDE)
}
