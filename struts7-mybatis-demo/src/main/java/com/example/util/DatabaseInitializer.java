package com.example.util;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class DatabaseInitializer implements ServletContextListener {
    private static final Logger logger = LogManager.getLogger(DatabaseInitializer.class);
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        logger.info("应用程序启动 - 开始数据库初始化");
        
        // MyBatisUtil 的静态代码块会自动初始化数据库
        // a 这里只需要确保 MyBatisUtil 类被加载
        try {
            Class.forName("com.example.util.MyBatisUtil");
            logger.info("数据库初始化完成");
        } catch (ClassNotFoundException e) {
            logger.error("加载 MyBatisUtil 类失败: " + e.getMessage(), e);
        }
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        logger.info("应用程序关闭");
    }
}