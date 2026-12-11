package com.demo;

/**
 * 登录验证服务（V1.0）
 * 对应需求 LOGIN-1 的四条验收标准 AC-1 ~ AC-4
 */
public class LoginService {

    /** 系统内置的唯一有效账号 */
    private static final String VALID_USERNAME = "admin";

    /** 系统内置的唯一有效密码 */
    private static final String VALID_PASSWORD = "password123";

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

        // AC-1：账号与密码同时正确，返回 Token
        // AC-2、AC-4：任一项不匹配，落到最后的 return null
        if (VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password)) {
            return TOKEN_PREFIX + System.currentTimeMillis();
        }

        return null;
    }
}
