package com.yurito.middleware.db.router;

/**
 * @author Yurito
 * @description 数据源基础配置
 * @create 2025/9/2 17:26
 */
public class DBRouterBase {

    private String tbIdx;

    public String getTbIdx() {
        return DBContextHolder.getTBKey();
    }

}
