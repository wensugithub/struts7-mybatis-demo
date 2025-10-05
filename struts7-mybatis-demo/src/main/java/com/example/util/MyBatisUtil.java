package com.example.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.Reader;

public class MyBatisUtil {
    private static final Logger logger = LogManager.getLogger(MyBatisUtil.class);
    private static SqlSessionFactory sqlSessionFactory;
    
    static {
        try {
            logger.info("开始初始化 MyBatis SqlSessionFactory...");
            
            String resource = "mybatis-config.xml";
            Reader reader = Resources.getResourceAsReader(resource);
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
            
            logger.info("MyBatis SqlSessionFactory 初始化成功");
            
            // a 初始化数据库
            initializeDatabase();
            
        } catch (IOException e) {
            logger.error("初始化 MyBatis SqlSessionFactory 失败: " + e.getMessage(), e);
            throw new RuntimeException("MyBatis 初始化失败", e);
        } catch (Exception e) {
            logger.error("数据库初始化失败: " + e.getMessage(), e);
            throw new RuntimeException("数据库初始化失败", e);
        }
    }
    
    private static void initializeDatabase() {
        // a修正：使用明确的类型声明，而不是 var（Java 8 不支持 var）
        SqlSession session = null;
        try  {
        	session = sqlSessionFactory.openSession();
            logger.debug("开始初始化数据库...");
            
            // a创建用户表
            session.getMapper(com.example.mapper.UserMapper.class).createUserTable();
            logger.debug("用户表创建成功");
            
            // a 清空现有数据
            //session.getMapper(com.example.mapper.UserMapper.class).deleteAllUsers();
            session.delete("com.example.mapper.UserMapper.deleteAllUsers");
            logger.debug("清空用户表数据");
            
            // a 插入示例数据
            session.getMapper(com.example.mapper.UserMapper.class).insertSampleData();
            session.commit();
            logger.debug("示例数据插入成功");
            
            // a 验证数据
            int userCount = session.getMapper(com.example.mapper.UserMapper.class).getUserCount();
            logger.info("数据库初始化完成，当前用户数量: " + userCount);
            
        } catch (Exception e) {
        	if (session != null) {
                session.rollback();
            }
            logger.error("数据库初始化失败: " + e.getMessage(), e);
            throw new RuntimeException("数据库初始化失败", e);
        }
    }
    
    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
}