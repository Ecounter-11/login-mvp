package com.demo;

import java.util.Map;

/**
 * 登录验证服务
 * V1.0 对应 LOGIN-1 的四条验收标准 AC-1 ~ AC-4
 * V1.1 变更对应 LOGIN-4：账号数据改用 static Map 存储，支持多账号
 */
public class LoginService {

    /**
     * 账号表：key 为用户名，value 为密码。
     * 新增或删除账号只需改这张表，下面的校验逻辑不用动。
     */
    private static final Map<String, String> USERS = Map.of(
            "admin", "password123",
            "guest", "guest123"
    );

    /** Token 前缀，拼接时间戳后可保证非空且每次不同 */
    private static final String TOKEN_PREFIX = "TOKEN-";

    /**
     * 校验账号密码
     *
     * @param username 账号
     * @param password 密码
     * @return 校验通过返回非空 Token；任一条件不满足返回 null
     */
    public String login(String username, String password) {

        // AC-3：用户名或密码为 null，直接拒绝
        if (username == null || password == null) {
            return null;
        }

        // AC-3：用户名或密码为空串（含纯空格），直接拒绝
        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            return null;
        }

        // 到账号表里查该用户名对应的密码
        String expectedPassword = USERS.get(username);

        // AC-1：账号存在且密码一致，返回 Token
        // AC-2、AC-4：账号不存在（查不到）或密码不一致，落到最后的 return null
        if (expectedPassword != null && expectedPassword.equals(password)) {
            return TOKEN_PREFIX + System.currentTimeMillis();
        }

        return null;
    }
}
