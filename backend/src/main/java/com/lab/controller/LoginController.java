package com.lab.controller;

import com.lab.common.R;
import com.lab.entity.User;
import com.lab.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户登录 / 注册。
 *
 * 改造点：
 * 1. 删掉了 @CrossOrigin，跨域统一放到 CorsConfig 里配置。
 * 2. 登录逻辑改为调用 userService.login()，密码走 BCrypt 校验。
 * 3. 新增 /api/user/register 接口，方便自己注册测试账号。
 *
 * 注意：token 目前只是拼字符串，服务端没有校验，也不存在 Redis 里。
 * 这是这个项目最大的短板，面试被问到要如实承认（说法见《改造说明.md》）。
 */
@RestController
@RequestMapping("/api/user")
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public R<String> login(@RequestBody LoginDTO loginDTO) {
        if (loginDTO.getUsername() == null || loginDTO.getPassword() == null) {
            return R.error("用户名和密码不能为空");
        }

        User user = userService.login(loginDTO.getUsername(), loginDTO.getPassword());
        if (user == null) {
            return R.error("用户名或密码错误");
        }

        String token = "token-" + user.getId() + "-" + System.currentTimeMillis();
        return R.ok(token);
    }

    @PostMapping("/register")
    public R<String> register(@RequestBody LoginDTO loginDTO) {
        if (loginDTO.getUsername() == null || loginDTO.getPassword() == null) {
            return R.error("用户名和密码不能为空");
        }
        boolean ok = userService.register(loginDTO.getUsername(), loginDTO.getPassword(), 0);
        return ok ? R.ok("注册成功") : R.error("用户名已存在");
    }

    static class LoginDTO {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
