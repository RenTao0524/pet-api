# pet-api

宠物小程序（Taro 微信小程序）的 Java 后端 API 启动项目。

本项目作为 [pet-miniprogram](https://github.com/RenTao0524/pet-miniprogram) 的配套后端，提供一组简单的 RESTful API，用于本地开发和前后端联调。当前使用内存占位数据，没有集成真实数据库和认证系统。

## 技术栈

- Spring Boot 3.3（基于 Spring Framework 6）
- Java 17（兼容 Java 21）
- Maven 3.8+
- H2 数据库依赖已预留，尚未启用

## 环境要求

- JDK 17 或更高版本
- Maven 3.8 或更高版本
- （可选）curl 或任意 HTTP 客户端，用于测试接口

## 如何运行

```bash
# 克隆仓库后进入项目根目录
mvn spring-boot:run
```

服务默认运行在：**http://localhost:8080**

首次运行会下载 Maven 依赖，请保持网络畅通。

## 可用的接口

### 1. 健康检查

```bash
curl http://localhost:8080/actuator/health
```

预期响应：

```json
{
  "status": "UP"
}
```

### 2. 查询全部宠物列表

```bash
curl http://localhost:8080/api/pets
```

### 3. 根据 ID 查询单个宠物

```bash
curl http://localhost:8080/api/pets/1
```

示例响应：

```json
{
  "id": 1,
  "name": "球球",
  "type": "金毛寻回犬",
  "age": 2,
  "description": "活泼好动，喜欢接飞盘。",
  "imageUrl": "https://example.com/dog1.jpg"
}
```

## 项目结构

```text
.
├── pom.xml
├── README.md
├── .gitignore
└── src
    ├── main
    │   ├── java/com/pet/backend
    │   │   ├── PetBackendApplication.java   # 启动类
    │   │   ├── config/CorsConfig.java       # 跨域配置
    │   │   ├── controller/PetController.java # REST 控制器
    │   │   ├── model/Pet.java                 # 宠物领域模型
    │   │   └── service/PetService.java        # 内存宠物数据
    │   └── resources
    │       └── application.yml                # 应用配置
    └── test/java/com/pet/backend
        └── PetBackendApplicationTests.java    # 启动上下文测试
```

## 跨域说明

为了方便本地小程序调试，`cors.allowed-origins` 默认配置为 `*`（即允许所有来源）。
请在生产环境修改为小程序正式上线域名，例如：

```yaml
cors:
  allowed-origins: "https://your-mini-program-domain.com"
```

## 切换到真实数据库

当前 `PetService` 使用内存中的占位数据。如需接入真实数据库，请按以下步骤操作：

1. 在 `application.yml` 中取消 `spring.datasource` 相关配置的注释，并填写正确的数据库连接信息。
2. 引入 `spring-boot-starter-data-jpa` 依赖。
3. 将 `Pet` 改造为 JPA 实体，并把 `PetService` 替换为 Repository 数据访问层。

## 注意事项

- 请勿提交任何包含密码、密钥、Token 等敏感信息的配置文件。
- 本地配置可以新建 `application-local.yml`，并放入 `.gitignore` 中，避免误提交。
