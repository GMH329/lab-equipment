package com.lab;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * 冒烟测试：能启动整个 Spring 上下文，说明 Bean 装配、数据源、Mapper 都正常。
 * 用 local profile（H2 内存库），不依赖本机 MySQL。
 */
@SpringBootTest
@ActiveProfiles("local")
class BackendApplicationTests {

	@Test
	void contextLoads() {
	}

}
