<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Struts 7 + MyBatis 演示项目</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; line-height: 1.6; }
        h1 { color: #333; border-bottom: 2px solid #eee; padding-bottom: 10px; }
        h2 { color: #666; margin-top: 30px; }
        ul { list-style-type: none; padding: 0; }
        li { margin: 15px 0; }
        a { text-decoration: none; color: #0066cc; padding: 8px 15px; border: 1px solid #0066cc; border-radius: 4px; display: inline-block; }
        a:hover { background-color: #0066cc; color: white; }
        .tech-stack { background-color: #f5f5f5; padding: 20px; border-radius: 5px; margin: 20px 0; }
    </style>
</head>
<body>
    <h1>Struts 7 + MyBatis 演示项目</h1>
    
    <div class="tech-stack">
        <h2>技术栈</h2>
        <ul>
            <li>🔹 Struts 7.0.3</li>
            <li>🔹 MyBatis 3.5.19</li>
            <li>🔹 Log4j 2.21.1</li>
            <li>🔹 Java 17 (OpenJDK)</li>
            <li>🔹 Tomcat 10.0</li>
            <li>🔹 H2 内存数据库</li>
        </ul>
    </div>
    
    <h2>功能演示</h2>
    <ul>
        <li><a href="<s:url action='userList'/>">📋 查看用户列表</a></li>
        <li><a href="<s:url action='userSearch'/>">🔍 搜索用户</a></li>
    </ul>
    
    <h2>项目特性</h2>
    <ul>
        <li>✅ 完整的 CRUD 操作</li>
        <li>✅ 用户搜索功能</li>
        <li>✅ 详细的日志记录</li>
        <li>✅ 错误处理机制</li>
        <li>✅ 响应式界面设计</li>
    </ul>
</body>
</html>