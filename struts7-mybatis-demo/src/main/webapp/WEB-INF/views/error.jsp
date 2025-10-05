<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>错误页面</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; text-align: center; }
        h1 { color: #d32f2f; }
        .error-container { background-color: #ffebee; padding: 30px; border-radius: 5px; margin: 20px 0; }
        .back-link { display: inline-block; margin-top: 20px; padding: 10px 15px; background-color: #666; color: white; text-decoration: none; border-radius: 4px; }
        .back-link:hover { background-color: #555; }
    </style>
</head>
<body>
    <h1>⚠️ 发生错误</h1>
    
    <div class="error-container">
        <s:if test="hasActionErrors()">
            <s:actionerror/>
        </s:if>
        <s:else>
            <p>系统处理您的请求时发生了错误。</p>
            <p>请稍后重试或联系系统管理员。</p>
        </s:else>
    </div>
    
    <a href="<s:url action='index'/>" class="back-link">返回首页</a>
</body>
</html>