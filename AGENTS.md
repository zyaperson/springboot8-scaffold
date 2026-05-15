# AGENTS.md

本文件是 `springboot8-scaffold` 的 AI 编程助手指令。默认遵循阿里巴巴 Java 开发手册/P3C；本文只记录本项目特有的增量约束。后续规则按需短句追加，避免长文档占用上下文。

## 项目基线

- 技术栈：Java 8、Spring Boot 2.7.18、Maven 多模块、纯 Web API。
- 默认包前缀：`com.example.scaffold`。
- 默认构建入口：根目录 `pom.xml`。
- 当前已内置 `springdoc-openapi-ui:1.8.0`；不内置数据库、Redis、登录鉴权、权限系统。
- 代码优先服务于脚手架复用性，避免过早引入重架构。

## AI 工作规则

- 修改前先读相关 POM、配置、包结构和已有实现。
- 以最小可行改动完成当前需求，不夹带无关重构。
- 保持模块边界稳定；确需改变时先说明影响。
- 遇到用户新要求与本文冲突时，按用户最新明确要求执行，并说明偏离点。
- 实现后按改动范围运行合适验证；未运行要说明原因。

## 模块职责

| 模块 | 职责 |
| --- | --- |
| `scaffold-api` | API 契约：请求、查询、响应、DTO、枚举 |
| `scaffold-common` | 公共能力：统一返回、异常、常量、工具、校验 |
| `scaffold-app` | 启动与业务：Controller、Service、Manager、配置、处理器、转换器 |

## 包与对象放置

| 目录 | 放置内容 |
| --- | --- |
| `api.request` | 新增、修改、提交类 HTTP 入参，如 `UserCreateRequest` |
| `api.query` | 查询、分页、筛选类 HTTP 入参，如 `UserPageQuery` |
| `api.response` | HTTP 出参业务对象，如 `UserDetailResponse` |
| `api.dto` | 服务间或模块内传输对象，如 `UserDTO` |
| `api.enums` | API 可暴露枚举，枚举类以 `Enum` 结尾 |
| `common.result` | 统一返回壳、错误码、结果枚举 |
| `common.exception` | 业务异常和基础异常 |
| `app.controller` | Controller，只做协议适配、校验、调用 Service |
| `app.service` / `app.service.impl` | 业务接口与实现 |
| `app.manager` | 复用业务过程、第三方调用、多资源组合 |
| `app.converter` | Request、DTO、Response 等对象转换 |
| `app.mapper` | 持久层 Mapper 接口 |
| `app.entity` | 数据库表映射实体 |

## 编码偏好

- 全面拥抱 Java 8：可使用 Lambda、Stream、Optional、方法引用、`java.time`。
- Java 8 特性服务于可读性；复杂 Stream 链和过度函数式写法应拆成具名方法。
- 优先使用 Lombok，避免手写 getter、setter、构造器、toString；Spring Bean 优先构造器注入，可配合 `@RequiredArgsConstructor`。
- 优先使用 Hutool 处理字符串、集合、转换、校验、脱敏等基础能力，避免重复造轮子。
- 日期时间优先使用 `java.time`；新增业务字段避免使用 `Date`、`Calendar`。
- 依赖由父 POM 统一管理版本；新增依赖必须有明确用途。

## 质量底线

- 可读性优先于炫技；命名和方法抽取优先于注释堆叠。
- 注释只解释原因、边界、业务规则和非显然取舍，不解释显而易见的代码。
- Controller 不写复杂业务逻辑；核心业务放 Service，复用编排放 Manager。
- 统一使用 SLF4J 日志，不使用 `System.out.println`。
- 外部输入必须校验；响应不得暴露堆栈、路径、密钥、Token 等敏感信息。
- 金额使用 `BigDecimal`，不得使用 `float` 或 `double`。
- 修复缺陷时优先补能复现问题的测试。

## 禁止项

- 不擅自升级 Java、Spring Boot 或重组 Maven 模块。
- 不擅自引入数据库、Redis、鉴权等未确认能力；不擅自更换 Swagger 方案或升级到 springdoc v2。
- 不让 `scaffold-api` 依赖 `spring-boot-starter-web`。
- 不让 `scaffold-common` 反向依赖 `scaffold-api`。
- 不回滚用户已有改动，不执行破坏性 Git 操作。
- 不提交敏感配置、构建产物、IDE 私有文件。

## 验证命令

```bash
mvn clean test
mvn -pl scaffold-app spring-boot:run
```

文档-only 变更不需要运行 Maven；修改 POM、Java 代码或配置后，应按影响范围执行验证。
