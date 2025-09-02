package com.yurito.middleware.db.router.annotation;

import java.lang.annotation.*;

/**
 * @author Yurito
 * @description 路由注解
 * @create 2025/9/2 15:46
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface DBRouter {

    /** 分库分表字段 */
    String key() default "";

}
