package com.yurito.middleware.db.router.dynamic;

import com.yurito.middleware.db.router.DBContextHolder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

/**
 * @author Yurito
 * @description
 * @create 2025/9/2 16:00
 */
public class DynamicDataSource extends AbstractRoutingDataSource {

    @Value("${yurito-db-router.jdbc.datasource.default}")
    private String defaultDataSource;

    @Override
    protected Object determineCurrentLookupKey() {
        if (DBContextHolder.getDBKey() == null){
            return defaultDataSource;
        }else {
            return "db" + DBContextHolder.getDBKey();
        }
    }
}