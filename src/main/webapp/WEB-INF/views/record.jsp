<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>云图书馆 - 借阅记录</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: 'Microsoft YaHei', sans-serif;
            background: #f5f5f5;
            min-height: 100vh;
        }
        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .header h1 {
            font-size: 24px;
        }
        .header-nav {
            display: flex;
            gap: 20px;
        }
        .header-nav a {
            color: white;
            text-decoration: none;
            padding: 8px 16px;
            border-radius: 5px;
            transition: background 0.3s;
        }
        .header-nav a:hover {
            background: rgba(255,255,255,0.2);
        }
        .container {
            max-width: 1200px;
            margin: 30px auto;
            padding: 0 20px;
        }
        .page-title {
            color: #333;
            margin-bottom: 20px;
            font-size: 22px;
        }
        .search-form {
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            margin-bottom: 20px;
            display: flex;
            gap: 15px;
            flex-wrap: wrap;
            align-items: center;
        }
        .search-form input {
            padding: 10px 15px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
            width: 200px;
        }
        .search-form input:focus {
            outline: none;
            border-color: #667eea;
        }
        .search-form button {
            padding: 10px 25px;
            background: #667eea;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 14px;
        }
        .search-form button:hover {
            background: #5a6fd6;
        }
        .record-table {
            background: white;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        .record-table table {
            width: 100%;
            border-collapse: collapse;
        }
        .record-table th,
        .record-table td {
            padding: 15px;
            text-align: left;
            border-bottom: 1px solid #eee;
        }
        .record-table th {
            background: #667eea;
            color: white;
        }
        .record-table tr:hover {
            background: #f8f9fa;
        }
        .pagination {
            display: flex;
            justify-content: center;
            gap: 10px;
            margin-top: 20px;
            padding: 20px;
        }
        .pagination a {
            padding: 8px 16px;
            background: white;
            color: #333;
            text-decoration: none;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .pagination a:hover,
        .pagination a.active {
            background: #667eea;
            color: white;
        }
        .no-data {
            text-align: center;
            color: #999;
            padding: 40px;
            font-size: 16px;
        }
    </style>
</head>
<body>
    <div class="header">
        <h1>云图书馆系统</h1>
        <div class="header-nav">
            <a href="${pageContext.request.contextPath}/book/selectNewBooks">最新图书</a>
            <a href="${pageContext.request.contextPath}/book/search">图书查询</a>
            <a href="${pageContext.request.contextPath}/book/searchBorrowed">我的借阅</a>
            <a href="${pageContext.request.contextPath}/record/searchRecords">借阅记录</a>
            <a href="${pageContext.request.contextPath}/user/logout">退出登录</a>
        </div>
    </div>

    <div class="container">
        <h2 class="page-title">借阅历史记录</h2>
        
        <form class="search-form" action="${pageContext.request.contextPath}/record/searchRecords" method="get">
            <input type="text" name="bookname" placeholder="图书名称" value="${search.bookname}">
            <button type="submit">搜索</button>
        </form>
        
        <c:choose>
            <c:when test="${not empty pageResult.rows}">
                <div class="record-table">
                    <table>
                        <thead>
                            <tr>
                                <th>记录ID</th>
                                <th>图书名称</th>
                                <th>ISBN</th>
                                <th>借阅人</th>
                                <th>借阅时间</th>
                                <th>归还时间</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${pageResult.rows}" var="record">
                                <tr>
                                    <td>${record.id}</td>
                                    <td>${record.bookname}</td>
                                    <td>${record.bookisbn}</td>
                                    <td>${record.borrower}</td>
                                    <td>${record.borrowTime}</td>
                                    <td>${record.remandTime}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                
                <div class="pagination">
                    <c:if test="${pageNum > 1}">
                        <a href="${gourl}?pageNum=${pageNum - 1}&bookname=${search.bookname}">上一页</a>
                    </c:if>
                    <a class="active">${pageNum}</a>
                    <c:if test="${pageResult.rows.size() >= 10}">
                        <a href="${gourl}?pageNum=${pageNum + 1}&bookname=${search.bookname}">下一页</a>
                    </c:if>
                </div>
            </c:when>
            <c:otherwise>
                <div class="no-data">暂无借阅记录</div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
