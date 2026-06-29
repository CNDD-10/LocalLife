# 黑马点评 (hm-dianping)

一个基于 Spring Boot + MyBatis-Plus + Redis 的大众点评类店铺点评平台。

## 技术栈

- **后端框架**: Spring Boot 2.3.12
- **ORM**: MyBatis-Plus 3.4.3
- **数据库**: MySQL
- **缓存**: Redis (Lettuce + Redisson)
- **工具库**: Hutool 5.7.17
- **语言**: Java 8

## 核心功能

### 1. 商户查询
- 商户缓存（穿透/击穿/雪崩防御）
- Redis GEO 地理空间搜索（附近商户）
- 商户类型分类查询

### 2. 优惠券秒杀
- Redis Lua 脚本原子校验（库存 + 一人一单）
- Redis Streams 异步下单
- 分布式锁（Redisson）
- 全局唯一 ID 生成器

### 3. 达人探店
- 博客发布与推送（粉丝 Feed 流）
- 点赞功能（Redis ZSet）
- 滚动分页（时间线模式）

### 4. 好友关注
- 关注/取关（共同关注）
- Feed 流推送

### 5. 用户功能
- 手机号验证码登录
- 签到功能（Redis BitMap）
- UV 统计（Redis HyperLogLog）

## 快速开始

### 环境要求
- JDK 8+
- MySQL 5.7+
- Redis 6.0+

### 配置
编辑 `src/main/resources/application.yaml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/hmdp?useSSL=false&serverTimezone=UTC
    username: root
    password: your_password
  redis:
    host: your_redis_host
    port: 6379
    password: your_redis_password
```

### 数据库初始化
执行 `src/main/resources/db/hmdp.sql` 创建表结构。

### 运行
```bash
mvn spring-boot:run
```
应用启动后访问: http://localhost:8081

## 项目结构

```
src/main/java/com/hmdp/
├── config/          # 配置类（MVC、MyBatis、Redisson、异常处理）
├── controller/      # 控制器层
├── dto/             # 数据传输对象
├── entity/          # 实体类
├── mapper/          # MyBatis 映射接口
├── service/         # 服务接口与实现
└── utils/           # 工具类（缓存、锁、ID生成器、正则等）
```

## 注意事项

- 本项目为学习用途的演示项目
- 生产环境建议使用 BCrypt 替代 MD5 进行密码加密
- 生产环境请使用环境变量或配置中心管理敏感凭证
- 建议添加数据库索引以提升查询性能
