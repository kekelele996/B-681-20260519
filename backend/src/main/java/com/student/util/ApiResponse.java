package com.student.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 统一响应工具类
 * 封装所有接口的响应格式，保证前后端交互结构一致。
 *
 * 响应结构（对前端透明，保持原有字段不变）：
 *   成功：{ success: true,  data: ..., message: "...", total: N, ... }
 *   失败：{ success: false, message: "错误原因", ... }
 *
 * 新增接口时直接调用本类的静态方法即可，无需再手写 HashMap 组装。
 */
public final class ApiResponse {

    private ApiResponse() {
    }

    /** 200 OK + 单条数据 */
    public static ResponseEntity<Map<String, Object>> ok(Object data) {
        return build(HttpStatus.OK, true, data, null, null, null);
    }

    /** 200 OK + 单条数据 + 消息 */
    public static ResponseEntity<Map<String, Object>> ok(Object data, String message) {
        return build(HttpStatus.OK, true, data, message, null, null);
    }

    /** 200 OK + 列表数据 + total 计数 */
    public static ResponseEntity<Map<String, Object>> okList(List<?> list) {
        return build(HttpStatus.OK, true, list, null, list == null ? 0 : list.size(), null);
    }

    /** 200 OK + 列表数据 + total 计数 + 消息 */
    public static ResponseEntity<Map<String, Object>> okList(List<?> list, String message) {
        return build(HttpStatus.OK, true, list, message, list == null ? 0 : list.size(), null);
    }

    /** 200 OK + 无数据（如删除成功） */
    public static ResponseEntity<Map<String, Object>> okMessage(String message) {
        return build(HttpStatus.OK, true, null, message, null, null);
    }

    /** 201 Created + 数据 + 消息 */
    public static ResponseEntity<Map<String, Object>> created(Object data, String message) {
        return build(HttpStatus.CREATED, true, data, message, null, null);
    }

    /** 400 Bad Request + 错误消息 */
    public static ResponseEntity<Map<String, Object>> badRequest(String message) {
        return build(HttpStatus.BAD_REQUEST, false, null, message, null, null);
    }

    /** 401 Unauthorized + 错误消息 */
    public static ResponseEntity<Map<String, Object>> unauthorized(String message) {
        return build(HttpStatus.UNAUTHORIZED, false, null, message, null, null);
    }

    /** 404 Not Found + 错误消息 */
    public static ResponseEntity<Map<String, Object>> notFound(String message) {
        return build(HttpStatus.NOT_FOUND, false, null, message, null, null);
    }

    /**
     * 构造含附加字段的响应（用于登录等特殊场景，如 token、user 字段）
     * extra 中的键值对会被合并进最终的响应体。
     */
    public static ResponseEntity<Map<String, Object>> okWithExtra(Object data, String message, Map<String, Object> extra) {
        return build(HttpStatus.OK, true, data, message, null, extra);
    }

    private static ResponseEntity<Map<String, Object>> build(
            HttpStatus status,
            boolean success,
            Object data,
            String message,
            Integer total,
            Map<String, Object> extra) {
        Map<String, Object> body = new HashMap<>();
        body.put("success", success);
        if (data != null) {
            body.put("data", data);
        }
        if (message != null) {
            body.put("message", message);
        }
        if (total != null) {
            body.put("total", total);
        }
        if (extra != null) {
            body.putAll(extra);
        }
        return ResponseEntity.status(status).body(body);
    }
}
