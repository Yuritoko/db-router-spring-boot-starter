package com.yurito.middleware.test;

import com.yurito.middleware.db.router.annotation.DBRouter;

/**
 * @author Yurito
 * @description
 * @create 2025/9/2 18:40
 */

    public interface IUserDao {

        @DBRouter(key = "userId")
        void insertUser(String req);

    }

