# springboot8-scaffold

## 项目介绍

这是一个基于 Java 8 + Spring Boot 2.7.18 的后端 Web API 基础脚手架，适合快速创建 CRM、ERP、运营后台、业务中台等 Java 后端项目。

脚手架当前只提供通用 Web API 基础能力，不默认绑定数据库、Redis、登录鉴权等具体技术方案，方便后续项目按实际业务选择扩展。

## 技术栈

- Java 8
- Spring Boot 2.7.18
- Maven 多模块
- Lombok：减少 getter、setter、构造器等样板代码
- Hutool：常用字符串、集合、转换、校验等工具
- MapStruct：对象转换
- Guava：集合、缓存前置类型、函数式辅助等工具
- springdoc-openapi-ui 1.8.0：Swagger / OpenAPI 接口文档

## 模块说明

| 模块 | 说明 |
| --- | --- |
| `scaffold-api` | API 契约模块，放 `request`、`query`、`response`、`dto`、`enums` |
| `scaffold-common` | 公共基础模块，放统一返回、异常、常量、工具、校验 |
| `scaffold-app` | 应用启动模块，放 controller、service、manager、mapper、entity、config、handler、converter |

## 快速启动

Windows PowerShell：

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd -pl scaffold-app spring-boot:run
```

macOS / Linux：

```bash
./mvnw clean test
./mvnw -pl scaffold-app spring-boot:run
```

启动后验证健康检查：

```text
GET http://localhost:8080/api/health
```

## 接口文档

启动应用后访问 Swagger UI：

```text
http://localhost:8080/api/swagger-ui/index.html
```

OpenAPI JSON：

```text
http://localhost:8080/api/v3/api-docs
```

## 统一返回结构

所有对外 Web API 默认返回 `scaffold-common` 中的 `Result<T>`。

```json
{
  "code": "000000",
  "message": "success",
  "data": {},
  "traceId": null,
  "timestamp": "2026-05-14 10:00:00"
}
```

基础错误码：

| code | 说明 |
| --- | --- |
| `000000` | 成功 |
| `A0400` | 请求参数错误 |
| `A0405` | 请求方法不支持 |
| `B0001` | 业务异常 |
| `B0500` | 系统异常 |

## 链路追踪与日志

每个请求都会带一个 `traceId`。

- 客户端可以通过请求头 `X-Trace-Id` 传入。
- 如果客户端没有传，服务端会自动生成。
- `traceId` 会写入响应头、`Result.traceId` 和日志 MDC。
- 日志格式由 `scaffold-app/src/main/resources/logback-spring.xml` 统一配置。

## 分页模型

分页查询入参使用 `PageQuery`。

分页响应使用 `PageResponse<T>`。

后续业务接口可以继承或组合这两个对象，避免每个接口重复定义 `pageNum`、`pageSize`、`total`、`records`。

## 新项目迁移修改清单

团队拿这个脚手架开发新项目时，可以按下面清单逐项修改。比如 CRM 项目可以把 `springboot8-scaffold` 改成 `crm-system`，ERP 项目可以改成 `erp-system`。

| 要修改的内容 | 当前值 | 示例目标值 | 修改位置 |
| --- | --- | --- | --- |
| 项目根目录名 | `springboot8-scaffold` | `crm-system` | 文件夹名称 |
| 根 Maven `groupId` | `com.example.scaffold` | `com.company.crm` | 根 `pom.xml` |
| 根 Maven `artifactId` | `springboot8-scaffold` | `crm-system` | 根 `pom.xml` |
| 根 Maven `name` | `springboot8-scaffold` | `crm-system` | 根 `pom.xml` |
| 根 Maven `description` | 脚手架当前项目描述 | CRM 系统后端服务 | 根 `pom.xml` |
| 子模块名称 | `scaffold-api`、`scaffold-common`、`scaffold-app` | `crm-api`、`crm-common`、`crm-app` | 根 `pom.xml`、各子模块 `pom.xml`、目录名 |
| Java 包名前缀 | `com.example.scaffold` | `com.company.crm` | `src/main/java`、`src/test/java` 下所有包声明和 import |
| 启动类名称 | `ScaffoldApplication` | `CrmApplication` | `scaffold-app` 启动类 |
| 扫描包 | `com.example.scaffold` | `com.company.crm` | 启动类 `@SpringBootApplication(scanBasePackages = "...")` |
| Spring 应用名 | `springboot8-scaffold` | `crm-system` | `application.yml` 的 `spring.application.name` |
| 服务端口 | `8080` | 按项目分配 | `application.yml` 的 `server.port` |
| 访问前缀 | `/api` | 按项目约定 | `application.yml` 的 `server.servlet.context-path` |
| Swagger 扫描包 | `com.example.scaffold.app.controller` | `com.company.crm.app.controller` | `application.yml` 的 `springdoc.packages-to-scan` |
| Swagger 标题 | `springboot8-scaffold API` | `crm-system API` | `OpenApiConfig` |
| Swagger 版本 | `0.0.1` | 项目实际版本 | `OpenApiConfig` |
| 日志包级别 | `com.example.scaffold` | `com.company.crm` | `application-dev.yml`、`application-prod.yml` |
| 项目说明文档 | 脚手架说明 | 业务项目说明 | `README.md` |
| AI 助手规则 | 脚手架包名和模块名 | 新项目包名和模块名 | `AGENTS.md` |

如果只是快速启动一个新项目，建议至少修改这些内容：项目根目录名、根 Maven 坐标、Java 包名前缀、启动类、`spring.application.name`、Swagger 标题、日志包名。

示例健康检查相关代码可以保留：

- `HealthController`
- `HealthDTO`
- `HealthResponse`
- `HealthConverter`

如果团队希望业务命名更统一，也可以把它们改成项目自己的健康检查命名，但不建议删除健康检查接口。

## 暂未内置能力

当前脚手架暂不内置以下能力：

- 数据库连接与持久层框架
- Redis
- 登录鉴权
- 权限系统
- Docker
- 代码生成器

`scaffold-app` 中已经预留 `mapper` 和 `entity` 包，但当前只作为目录占位。后续确认数据库方案后，再接入 MyBatis、MyBatis-Plus 或其他持久层框架。

## 常用命令

完整测试：

```powershell
.\mvnw.cmd clean test
```

只启动应用模块：

```powershell
.\mvnw.cmd -pl scaffold-app spring-boot:run
```

查看公共模块依赖树：

```powershell
.\mvnw.cmd dependency:tree -pl scaffold-common
```
