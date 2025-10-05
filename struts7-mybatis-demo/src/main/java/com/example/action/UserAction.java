package com.example.action;

import com.example.mapper.UserMapper;
import com.example.model.User;
import com.example.util.MyBatisUtil;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.interceptor.parameter.StrutsParameter;
import org.apache.ibatis.session.SqlSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class UserAction extends ActionSupport {
    private static final Logger logger = LogManager.getLogger(UserAction.class);
    
    private List<User> userList;
    private String message;
    private String searchName;
    private User user;
    private Long userId;
    
    // 用户列表
    public String list() {
        logger.info("========== 开始处理用户列表请求 ==========");
        
        try (SqlSession session = MyBatisUtil.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            userList = mapper.getAllUsers();
            
            message = "成功获取用户列表，共 " + userList.size() + " 条记录";
            logger.info(message);
            
            // 记录详细的用户信息（DEBUG级别）
            if (logger.isDebugEnabled()) {
                for (User user : userList) {
                    logger.debug("用户信息: " + user.toString());
                }
            }
            
            logger.info("========== 用户列表请求处理完成 ==========");
            return SUCCESS;
            
        } catch (Exception e) {
            message = "获取用户列表时发生错误: " + e.getMessage();
            logger.error(message, e);
            addActionError(message);
            return ERROR;
        }
    }
    
    // 用户搜索
    public String search() {
        logger.info("========== 开始处理用户搜索请求 ==========");
        logger.debug("搜索关键词: " + searchName);
        
        try (SqlSession session = MyBatisUtil.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            
            if (searchName != null && !searchName.trim().isEmpty()) {
                userList = mapper.getUserByName(searchName.trim());
                message = "找到 " + userList.size() + " 个匹配用户";
                logger.info(message);
            } else {
                // 如果没有搜索关键词，显示所有用户
                userList = mapper.getAllUsers();
                message = "显示所有用户，共 " + userList.size() + " 条记录";
                logger.info(message);
            }
            
            logger.info("========== 用户搜索请求处理完成 ==========");
            return SUCCESS;
            
        } catch (Exception e) {
            message = "搜索用户时发生错误: " + e.getMessage();
            logger.error(message, e);
            addActionError(message);
            return ERROR;
        }
    }
    
    // 添加用户
    public String add() {
        logger.info("========== 开始添加用户 ==========");
        
        try (SqlSession session = MyBatisUtil.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            
            if (user != null && user.getName() != null && user.getEmail() != null) {
                int result = mapper.insertUser(user);
                session.commit();
                
                if (result > 0) {
                    message = "用户添加成功: " + user.getName();
                    logger.info(message);
                    addActionMessage(message);
                } else {
                    message = "用户添加失败";
                    logger.warn(message);
                    addActionError(message);
                    return ERROR;
                }
            } else {
                message = "用户信息不完整";
                logger.warn(message);
                addActionError(message);
                return INPUT;
            }
            
            logger.info("========== 用户添加完成 ==========");
            return SUCCESS;
            
        } catch (Exception e) {
            message = "添加用户时发生错误: " + e.getMessage();
            logger.error(message, e);
            addActionError(message);
            return ERROR;
        }
    }
    
    // Getter 和 Setter 方法
    public List<User> getUserList() { return userList; }
    public void setUserList(List<User> userList) { this.userList = userList; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public String getSearchName() { return searchName; }
    @StrutsParameter(depth = 1)
    public void setSearchName(String searchName) { this.searchName = searchName; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}