package com.lab.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lab.entity.User;
import com.lab.mapper.UserMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 用户服务。
 *
 * 改造点：
 * 1. 密码不再明文比对。原来 SQL 里直接 eq(User::getPassword, password)，
 *    等于把明文密码发到数据库做字符串比较，数据库一被拖库，所有人密码全裸。
 * 2. 改成「先按用户名查人 → 再用 BCrypt 校验密码」。
 *    BCrypt 自带随机盐，同样的密码每次加密结果都不同，所以要 matches() 而不是 equals()。
 * 3. 新增 register()，用于注册和初始化默认账号。
 */
@Service
public class UserService extends ServiceImpl<UserMapper, User> {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * 登录校验：用户名存在 + 密码匹配才返回用户，否则返回 null。
     */
    public User login(String username, String rawPassword) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        User user = this.getOne(wrapper);

        if (user == null) {
            return null;
        }
        if (!encoder.matches(rawPassword, user.getPassword())) {
            return null;
        }
        return user;
    }

    /**
     * 注册：用户名重复返回 false，否则加密密码后入库。
     */
    public boolean register(String username, String rawPassword, Integer role) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        if (this.count(wrapper) > 0) {
            return false;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(encoder.encode(rawPassword));
        user.setRole(role == null ? 0 : role);
        user.setCreateTime(LocalDateTime.now());
        return this.save(user);
    }
}
