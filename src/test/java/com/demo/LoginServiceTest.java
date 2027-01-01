package com.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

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

    @Test
    @DisplayName("TC-005 V1.1 变更新增账号 guest 用正确密码登录，返回非空 Token")
    void shouldReturnTokenForNewGuestAccount() {
        String token = loginService.login("guest", "guest123");
        assertNotNull(token, "新增账号 guest 用正确密码必须返回非空 Token");
        assertTrue(token.startsWith("TOKEN-"), "Token 应以 TOKEN- 开头");
    }

    @Test
    @DisplayName("TC-006 V1.1 变更新增账号 guest 用错误密码，返回 null")
    void shouldReturnNullForNewGuestWithWrongPassword() {
        assertNull(loginService.login("guest", "wrong-password"), "新增账号密码错误必须返回 null");
    }

    /** 参数化测试：等价类划分与边界值分析，覆盖 AC-1~AC-4 与 V1.1 多账号 */
    @ParameterizedTest(name = "P-01 有效凭证 [{0}] / [{1}] 返回 TOKEN- 开头")
    @CsvSource({
            "admin, password123",
            "guest, guest123"
    })
    void shouldReturnTokenForValidCredentials(String username, String password) {
        String token = loginService.login(username, password);
        assertNotNull(token, "有效凭证必须返回非空 Token");
        assertTrue(token.startsWith("TOKEN-"), "Token 应以 TOKEN- 开头");
    }

    @ParameterizedTest(name = "P-02 无效凭证 [{0}] / [{1}] 返回 null")
    @CsvSource({
            "admin, wrong-password",
            "guest, wrong-password",
            "notexist, password123",
            "ADMIN, password123",
            "admin, Password123"
    })
    void shouldReturnNullForInvalidCredentials(String username, String password) {
        assertNull(loginService.login(username, password), "错误密码、账号不存在或大小写不符必须返回 null");
    }

    @ParameterizedTest(name = "P-03 用户名为空或纯空格 [{0}] 返回 null")
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldReturnNullWhenUsernameBlank(String username) {
        assertNull(loginService.login(username, "password123"), "用户名为 null、空串或纯空格必须返回 null");
    }

    @ParameterizedTest(name = "P-04 密码为空或纯空格 [{0}] 返回 null")
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldReturnNullWhenPasswordBlank(String password) {
        assertNull(loginService.login("admin", password), "密码为 null、空串或纯空格必须返回 null");
    }
}
