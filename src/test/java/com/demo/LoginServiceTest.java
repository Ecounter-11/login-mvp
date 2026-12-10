package com.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * LoginService 单元测试（V1.0）
 * 对应需求 LOGIN-1 的验收标准 AC-1 ~ AC-4
 * 对应测试用例 TC-001 ~ TC-004
 */
class LoginServiceTest {

    private final LoginService loginService = new LoginService();

    @Test
    @DisplayName("TC-001 正确用户名与正确密码，返回非空 Token")
    void shouldReturnTokenWhenCredentialsCorrect() {
        String token = loginService.login("admin", "password123");
        assertNotNull(token, "正确凭证必须返回非空 Token");
        assertTrue(token.startsWith("TOKEN-"), "Token 应以 TOKEN- 开头");
    }

    @Test
    @DisplayName("TC-002 正确用户名与错误密码，返回 null")
    void shouldReturnNullWhenPasswordWrong() {
        assertNull(loginService.login("admin", "wrong-password"), "密码错误必须返回 null");
    }

    @Test
    @DisplayName("TC-003 用户名或密码为 null 或空串，返回 null")
    void shouldReturnNullWhenParamBlank() {
        assertNull(loginService.login(null, "password123"), "用户名为 null 应返回 null");
        assertNull(loginService.login("admin", null), "密码为 null 应返回 null");
        assertNull(loginService.login("", "password123"), "用户名为空串应返回 null");
        assertNull(loginService.login("admin", ""), "密码为空串应返回 null");
        assertNull(loginService.login("   ", "password123"), "用户名纯空格应返回 null");
    }

    @Test
    @DisplayName("TC-004 用户名不存在，返回 null")
    void shouldReturnNullWhenUsernameNotExist() {
        assertNull(loginService.login("notexist", "password123"), "账号不存在必须返回 null");
    }
}
