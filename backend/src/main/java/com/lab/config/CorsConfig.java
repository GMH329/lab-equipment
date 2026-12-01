package com.lab.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 全局跨域配置。
 *
 * 改造原因：
 * 原来每个 Controller 上写 @CrossOrigin(origins = "http://localhost:5174")，
 * 有两个问题：
 *   1. 端口写死，前端换个端口（Vite 默认 5173）就跨域失败；
 *   2. 接口一多，每个类都要重复写一遍。
 * 改成全局配置后，统一在 /api/** 下放开跨域，端口用通配。
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOriginPatterns("http://localhost:*", "http://127.0.0.1:*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
