package com.job_portal.utils;

import java.util.HashMap;
import java.util.Map;

public class ApiResponse {

    public static Object success(Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", data);
        return response;
    }

    public static Object error(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        return response;
    }
}
