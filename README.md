# db-router-spring-boot-starter

[![License](https://img.shields.io/badge/license-Apache%202-4EB1BA.svg)](https://www.apache.org/licenses/LICENSE-2.0.html)
[![Spring Boot](https://img.shields.io/badge/spring--boot-2.3.5.RELEASE-blue)](https://spring.io/projects/spring-boot)
[![Maven Central](https://img.shields.io/badge/maven--central-1.0-green)](https://maven.apache.org/)

## 项目简介

db-router-spring-boot-starter 是一个基于 Spring Boot 的数据库路由组件，支持分库分表功能。该组件通过简单的注解方式实现数据库的动态路由，帮助开发者轻松实现数据的水平拆分。

### 为什么需要分库分表？

随着业务体量的增长和数据量的快速增加，单一数据库已经无法承载庞大的业务压力。为了提高系统性能和可扩展性，我们需要将数据分散存储到多个数据库和表中，以减轻单个数据库的压力。

### 分库分表的两种方式

1. **垂直拆分**：按照业务将表进行分类，分布到不同的数据库上，实现专库专用。
2. **水平拆分**：将同一个表的数据按照一定规则分散到多个数据库中，如 user_001、user_002 等。

本组件主要实现水平拆分的路由设计，将数据均匀分布到不同的库表中。

### 数据库路由设计的技术要点

实现一个完整的数据库路由组件需要掌握以下核心技术：

1. **AOP 切面拦截**：通过切面技术拦截带有路由注解的方法，处理分库分表逻辑。
2. **数据源动态切换**：在多个数据源之间进行连接切换，将数据分配到不同的数据库。
3. **数据库表寻址**：计算数据应该存储在哪个数据库、哪张表中，并通过 ThreadLocal 记录。
4. **数据散列算法**：确保数据均匀分配到不同的库表中，避免数据集中。
5. **SpringBoot Starter 开发**：采用 SpringBoot 自动配置机制，方便组件集成。

### 技术调研与借鉴

在设计过程中，我们借鉴了 JDK 源码中的一些优秀设计思想：

#### ThreadLocal

ThreadLocal 采用斐波那契散列法，能够让数据更加分散，在发生数据碰撞时进行开放寻址。

- 数据结构：散列表的数组结构
- 散列算法：斐波那契（Fibonacci）散列法
- 寻址方式：开放寻址法

#### HashMap

HashMap 采用扰动函数和拉链寻址的方式，让数据更加均匀分布。

- 数据结构：哈希桶数组 + 链表 + 红黑树
- 散列算法：扰动函数、哈希索引
- 寻址方式：拉链寻址解决数据碰撞

我将这些优秀的设计思想运用到数据库路由组件中，实现数据的均匀分布。

## 功能特性

- **动态数据源切换**：运行时根据路由键动态选择数据源
- **分库分表支持**：支持基于哈希算法的分库分表策略
- **无缝集成**：基于 Spring Boot Starter 的自动配置机制
- **注解驱动**：通过简单注解实现数据库路由
- **MyBatis 插件支持**：自动处理分表 SQL 的表名替换
- **灵活配置**：支持多种数据源配置和连接池参数设置
- **事务支持**：提供 TransactionTemplate 支持事务操作

## 系统要求

- JDK 1.8 或更高版本
- Spring Boot 2.3.5.RELEASE
- Maven 3.x 或更高版本
- MySQL 5.7 或更高版本（或其他兼容的数据库）

## 安装部署

### 1. 安装到本地 Maven 仓库

```bash
mvn clean install
```

### 2. Maven 依赖

在您的项目 pom.xml 中添加以下依赖：

```xml
<dependency>
    <groupId>com.yurito.middleware</groupId>
    <artifactId>db-router-spring-boot-starter</artifactId>
    <version>1.0</version>
</dependency>
```

## 配置说明

### application.yml 配置示例

```yaml
yurito-db-router:
  jdbc:
    datasource:
      dbCount: 2                  # 数据库数量
      tbCount: 4                  # 每个数据库的表数量
      routerKey: userId           # 路由字段
      list: db01,db02             # 数据源列表
      default: db01               # 默认数据源
      
      # 全局配置
      global:
        driver-class-name: com.mysql.jdbc.Driver
        type-class-name: com.zaxxer.hikari.HikariDataSource
        
      # 数据源 db01 配置
      db01:
        url: jdbc:mysql://127.0.0.1:3306/db01?useUnicode=true&characterEncoding=utf8
        username: root
        password: root
        pool:
          maximum-pool-size: 20
          minimum-idle: 5
          
      # 数据源 db02 配置
      db02:
        url: jdbc:mysql://127.0.0.1:3306/db02?useUnicode=true&characterEncoding=utf8
        username: root
        password: root
        pool:
          maximum-pool-size: 20
          minimum-idle: 5
```

### application.properties 配置示例

```properties
# 基础配置
yurito-db-router.jdbc.datasource.dbCount=2
yurito-db-router.jdbc.datasource.tbCount=4
yurito-db-router.jdbc.datasource.routerKey=userId
yurito-db-router.jdbc.datasource.list=db01,db02
yurito-db-router.jdbc.datasource.default=db01

# 全局配置
mini-db-router.jdbc.datasource.global.driver-class-name=com.mysql.jdbc.Driver
mini-db-router.jdbc.datasource.global.type-class-name=com.zaxxer.hikari.HikariDataSource

# 数据源 db01 配置
mini-db-router.jdbc.datasource.db01.url=jdbc:mysql://127.0.0.1:3306/db01?useUnicode=true&characterEncoding=utf8
mini-db-router.jdbc.datasource.db01.username=root
mini-db-router.jdbc.datasource.db01.password=root
mini-db-router.jdbc.datasource.db01.pool.maximum-pool-size=20
mini-db-router.jdbc.datasource.db01.pool.minimum-idle=5

# 数据源 db02 配置
mini-db-router.jdbc.datasource.db02.url=jdbc:mysql://127.0.0.1:3306/db02?useUnicode=true&characterEncoding=utf8
mini-db-router.jdbc.datasource.db02.username=root
mini-db-router.jdbc.datasource.db02.password=root
mini-db-router.jdbc.datasource.db02.pool.maximum-pool-size=20
mini-db-router.jdbc.datasource.db02.pool.minimum-idle=5
```

## 使用指南

### 1. 分库分表使用示例

```java
@Mapper
public interface IUserDao {

    @DBRouter(key = "userId")
    void insertUser(User user);

    @DBRouter(key = "userId")
    List<User> queryUserList(User req);
}
```

### 2. 仅分表使用示例

```java
@Mapper
@DBRouterStrategy(splitTable = true)
public interface IOrderDao {
    
    @DBRouter(key = "orderId")
    void insertOrder(Order order);
    
    @DBRouter(key = "orderId")
    List<Order> queryOrderList(Order req);
}
```

### 3. Service 层使用示例

```java
@Service
public class UserService {
    
    @Autowired
    private IUserDao userDao;
    
    public void insertUser(User user) {
        // 会根据 user 对象中的 userId 字段进行分库分表路由
        userDao.insertUser(user);
    }
    
    public List<User> queryUserList(String userId) {
        User req = new User();
        req.setUserId(userId);
        // 会根据 userId 进行分库分表路由
        return userDao.queryUserList(req);
    }
}
```

## 核心组件

### 1. 注解说明

- `@DBRouter`：用于标识需要进行数据库路由的方法或类
- `@DBRouterStrategy`：用于标识需要进行分表操作的类或方法

### 2. 核心类说明

- `DynamicDataSource`：动态数据源实现，继承自 Spring 的 AbstractRoutingDataSource
- `DBRouterStrategyHashCode`：基于哈希算法的路由策略实现
- `DynamicMybatisPlugin`：MyBatis 插件，用于动态修改 SQL 中的表名
- `DBContextHolder`：数据库上下文持有者，使用 ThreadLocal 存储路由信息
- `TransactionTemplate`：提供事务支持的编程式事务管理器

## 工作原理

1. **路由计算**：根据路由键（如 userId）通过哈希算法计算出库索引和表索引
2. **数据源切换**：通过 DynamicDataSource 在运行时动态选择对应的数据源
3. **SQL 修改**：通过 DynamicMybatisPlugin 拦截 SQL 语句并修改表名
4. **上下文管理**：使用 DBContextHolder 管理路由信息的线程安全

## 设计架构

整个数据库路由组件采用以下架构设计：

1. **数据库连接池配置**：按需配置多个数据库连接源，在这些连接池集合中进行动态切换操作
2. **AbstractRoutingDataSource**：Spring 提供的用于动态切换数据源的服务类，通过重写 determineCurrentLookupKey 方法实现数据源切换
3. **路由计算核心**：获取用于分库分表的字段，通过哈希值计算和扰动函数使数据尽可能均匀分布到各个库表中

## 注意事项

1. 数据库和表需要按照分库分表规则提前创建好
2. 路由字段必须在传入的对象中存在
3. 如果使用 Lombok，需要注意字段命名规范
4. 组件使用 ThreadLocal 存储路由信息，确保在同一线程中操作的一致性
5. 每次路由操作后需要清理 ThreadLocal 中的信息，避免内存泄漏

## 许可证

该项目采用 Apache License 2.0 许可证，详情请见 [LICENSE](LICENSE) 文件。

## 联系方式

- 作者：Yurito
- 邮箱：1961288620@qq.com
- GitHub：[https://github.com/Yuritoko](https://github.com/Yuritoko)