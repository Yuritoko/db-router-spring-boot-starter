package com.yurito.middleware.db.router.annotation;

import java.lang.annotation.*;

/**
 * @author Yurito
 * @description 路由策略，选择分表
 * @create 2025/9/2 15:48
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface DBRouterStrategy {

    boolean splitTable() default false;

}
