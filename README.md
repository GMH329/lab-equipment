# 实验室设备借用管理系统

一个前后端分离的设备借用管理系统，支持用户登录、设备列表查看、设备借用（带库存防超借）。

> 本项目已在本机（Windows + JDK 21 + Node 20）实际编译、启动、接口联调并做过并发压测，不是"只写了没跑通"的代码。

## 技术栈

| 层 | 技术 |
|---|---|
| 后端 | Java 21、Spring Boot 3.5、MyBatis-Plus 3.5、MySQL 8 / H2 |
| 前端 | Vue 3、Vue Router、Element Plus、Axios、Vite |
| 安全 | BCrypt 密码加密（spring-security-crypto） |

## 功能

- 用户登录 / 注册，密码 BCrypt 加密存储，数据库里看不到明文
- 设备列表展示（名称、总数、可用数量）
- 设备借用：数据库行锁（`SELECT ... FOR UPDATE`）+ 事务扣减库存，并发下不会超借
- 库存归零后设备状态自动置为「已借完」，前端按钮自动禁用
- 未登录访问设备页会被路由守卫弹回登录页

## 环境要求

- JDK 21（不要用 JDK 26，Lombok 会编译失败）
- Node.js 20+ 与 npm
- MySQL 8（正式运行用）。仅仅想体验的话可以不装，见下面「零依赖快速体验」

## 零依赖快速体验（不需要安装 MySQL）

后端内置 H2 内存数据库，启动即用，适合演示和面试现场跑：

```bash
cd backend
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

`local` profile 会读取 `application-local.yml`，自动用 H2 建表并插入 4 条示例设备数据。
注意：H2 是内存库，进程一停数据就没了，只用于演示。

## 正式运行（MySQL）

### 1. 建库建表

用 Navicat 或命令行执行 `docs/sql/init.sql`，会创建 `lab_equipment` 库、两张表和 4 条示例设备数据。

### 2. 配置数据库密码

`backend/src/main/resources/application.yml` 里用的是环境变量占位：

```yaml
password: ${DB_PASSWORD:123456}
```

推荐做法是设置系统环境变量 `DB_PASSWORD`，而不是把密码写进文件（这个仓库是公开的）。

### 3. 启动后端

```bash
cd backend
./mvnw spring-boot:run
```

启动成功后控制台会打印：`[DataInitializer] 已创建默认管理员账号：admin / 123456`

后端地址：http://localhost:8080

### 4. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端地址：http://localhost:5173

### 5. 登录

默认账号：`admin` / `123456`

## 接口说明

| 方法 | 路径 | 说明 |
|---|---|---|
| POST | `/api/user/login` | 登录，返回 token |
| POST | `/api/user/register` | 注册 |
| GET | `/api/equipment/list` | 设备列表 |
| POST | `/api/equipment/borrow/{id}` | 借用设备 |

## 本地实测结果

| 验证项 | 结果 |
|---|---|
| `mvnw compile` | BUILD SUCCESS，12 个源文件 |
| `mvnw test` | Tests run: 1, Failures: 0, Errors: 0 |
| 后端启动 | Tomcat 8080，H2 连接成功，启动耗时 2.6s |
| 正确密码登录 | 返回 `token-1-...` |
| 错误密码登录 | 返回「用户名或密码错误」（BCrypt 拒绝） |
| 借用 id=1 | 成功，可用数量 5 → 4 |
| 并发压测 | 12 个请求同时借 8 台设备：8 成功、4 拒绝，最终可用 0、状态置为已借完，**无超卖** |
| 前端首页 / 各 .vue 模块 | HTTP 200，Vite 8 编译通过 |
| 前后端联调 | 页面真实拉到后端数据，0 库存时按钮自动置灰 |

## 目录结构

```
lab-equipment/
├── backend/                     # Spring Boot 后端
│   └── src/main/
│       ├── java/com/lab/
│       │   ├── common/          # 统一响应 R
│       │   ├── config/          # 跨域、数据初始化
│       │   ├── controller/      # 接口层
│       │   ├── entity/          # 实体
│       │   ├── mapper/          # MyBatis-Plus Mapper
│       │   └── service/         # 业务层
│       └── resources/
│           ├── application.yml         # 正式配置（MySQL）
│           ├── application-local.yml   # 演示配置（H2 内存库）
│           └── schema-h2.sql           # H2 建表 + 示例数据
├── frontend/                    # Vue 3 前端
│   └── src/
│       ├── router/              # 路由 + 登录守卫
│       └── views/               # 登录页、设备列表页
└── docs/sql/init.sql            # MySQL 建表脚本
```

## 已知不足（后续计划）

- token 目前只是 `token-{id}-{时间戳}` 拼串，服务端没有校验，也没存 Redis。计划改成 JWT + 拦截器统一验签
- 借用没有记录表，查不到「谁借了什么、什么时候还」
- 只有 `contextLoads` 冒烟测试，缺少针对登录和借用并发行为的接口级测试

## 踩过的坑（供后来者参考）

1. **项目路径不要含中文**。放在 `C:\Users\某中文名\...` 下时，`mvnw.cmd` 会报 `could not open ...\lib\jvm.cfg`，看起来像 JDK 坏了，其实是 cmd 处理中文路径的编码问题。解决办法是把 JDK 和项目都放到纯英文路径（如 `C:\dev\`）。
2. **JDK 版本要 21**，用 JDK 26 编译会因为 Lombok 不兼容报「找不到 getter/setter」。
3. 前端原来 `package.json` 只声明了 `vue`，缺 `axios`、`element-plus`、`vue-router`，`npm install` 后页面白屏/报错。已补齐。
