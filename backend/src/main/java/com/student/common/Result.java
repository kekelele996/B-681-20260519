package com.student.common;

import java.util.HashMap;
import java.util.Map;

public class Result {
    private Map<String, Object> data = new HashMap<>();

    private Result() {}

    public static Result success() {
        Result result = new Result();
        result.data.put("success", true);
        return result;
    }

    public static Result success(Object data) {
        Result result = new Result();
        result.data.put("success", true);
        result.data.put("data", data);
        return result;
    }

    public static Result success(String message) {
        Result result = new Result();
        result.data.put("success", true);
        result.data.put("message", message);
        return result;
    }

    public static Result success(Object data, String message) {
        Result result = new Result();
        result.data.put("success", true);
        result.data.put("data", data);
        result.data.put("message", message);
        return result;
    }

    public static Result error(String message) {
        Result result = new Result();
        result.data.put("success", false);
        result.data.put("message", message);
        return result;
    }

    public Result put(String key, Object value) {
        this.data.put(key, value);
        return this;
    }

    public Map<String, Object> toMap() {
        return this.data;
    }
}
