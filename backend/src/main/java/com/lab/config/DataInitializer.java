package com.lab.config;

import com.lab.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 启动时初始化默认账号。
 *
 * 改造原因：
 * 密码改成 BCrypt 加密后，数据库里不能直接存明文 "123456"（BCrypt 每次加密结果都不一样，
 * 没法手写进 SQL 脚本）。所以改成应用启动时判断：如果 user 表为空，
 * 就用代码生成一个加密后的管理员账号。
 *
 * 这样做的额外好处：别人 clone 项目、建完表、启动服务，就能直接用 admin / 123456 登录，
 * 不需要你另外告诉他怎么造数据。
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) {
        if (userService.count() == 0) {
            boolean ok = userService.register("admin", "123456", 1);
            if (ok) {
                System.out.println("[DataInitializer] 已创建默认管理员账号：admin / 123456");
            }
        }
    }
}
