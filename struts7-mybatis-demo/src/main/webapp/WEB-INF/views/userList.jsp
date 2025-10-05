<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户列表</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        h1 { color: #333; }
        .search-form { background-color: #f9f9f9; padding: 20px; border-radius: 5px; margin: 20px 0; }
        .search-input { padding: 8px; width: 300px; border: 1px solid #ddd; border-radius: 4px; }
        .search-button { padding: 8px 16px; background-color: #0066cc; color: white; border: none; border-radius: 4px; cursor: pointer; }
        .search-button:hover { background-color: #0052a3; }
        table { border-collapse: collapse; width: 100%; margin: 20px 0; box-shadow: 0 2px 3px rgba(0,0,0,0.1); }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #f2f2f2; font-weight: bold; }
        .message { color: green; margin: 10px 0; padding: 10px; background-color: #f0fff0; border-radius: 4px; }
        .error { color: red; margin: 10px 0; padding: 10px; background-color: #fff0f0; border-radius: 4px; }
        .back-link { display: inline-block; margin-top: 20px; padding: 10px 15px; background-color: #666; color: white; text-decoration: none; border-radius: 4px; }
        .back-link:hover { background-color: #555; }
        .user-count { margin: 10px 0; color: #666; font-style: italic; }
    </style>
</head>
<body>
    <h1>用户列表</h1>
    
    <!-- 搜索表单 -->
    <div class="search-form">
        <s:form action="userSearch" method="post" theme="simple">
            <s:textfield name="searchName" placeholder="输入姓名搜索..." cssClass="search-input"/>
            <s:submit value="搜索用户" cssClass="search-button"/>
        </s:form>
    </div>
    
    <s:if test="hasActionMessages()">
        <div class="message">
            <s:actionmessage/>
        </div>
    </s:if>
    
    <s:if test="hasActionErrors()">
        <div class="error">
            <s:actionerror/>
        </div>
    </s:if>
    
    <s:if test="userList != null && !userList.isEmpty()">
        <div class="user-count">共找到 <strong><s:property value="userList.size()"/></strong> 条记录</div>
        
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>姓名</th>
                    <th>邮箱</th>
                </tr>
            </thead>
            <tbody>
                <s:iterator value="userList" status="status">
                    <tr>
                        <td><s:property value="id"/></td>
                        <td><s:property value="name"/></td>
                        <td><s:property value="email"/></td>
                    </tr>
                </s:iterator>
            </tbody>
        </table>
    </s:if>
    <s:else>
        <p>没有找到用户数据。</p>
    </s:else>
    
    <a href="<s:url action='index'/>" class="back-link">返回首页</a>
</body>
</html>