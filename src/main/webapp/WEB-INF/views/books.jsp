<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>云图书馆 - 图书查询</title>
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
        .book-table {
            background: white;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        .book-table table {
            width: 100%;
            border-collapse: collapse;
        }
        .book-table th,
        .book-table td {
            padding: 15px;
            text-align: left;
            border-bottom: 1px solid #eee;
        }
        .book-table th {
            background: #667eea;
            color: white;
        }
        .book-table tr:hover {
            background: #f8f9fa;
        }
        .book-status {
            display: inline-block;
            padding: 4px 12px;
            border-radius: 15px;
            font-size: 12px;
        }
        .status-available {
            background: #e8f5e9;
            color: #27ae60;
        }
        .status-borrowed {
            background: #fff3e0;
            color: #f39c12;
        }
        .status-returning {
            background: #fce4ec;
            color: #e74c3c;
        }
        .btn {
            display: inline-block;
            padding: 6px 12px;
            border-radius: 5px;
            text-decoration: none;
            font-size: 12px;
            cursor: pointer;
            border: none;
            margin: 2px;
        }
        .btn-primary {
            background: #667eea;
            color: white;
        }
        .btn-success {
            background: #27ae60;
            color: white;
        }
        .btn-warning {
            background: #f39c12;
            color: white;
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
        <h2 class="page-title">图书查询</h2>
        
        <form class="search-form" action="${pageContext.request.contextPath}/book/search" method="get">
            <input type="text" name="name" placeholder="图书名称" value="${search.name}">
            <input type="text" name="author" placeholder="作者" value="${search.author}">
            <input type="text" name="press" placeholder="出版社" value="${search.press}">
            <button type="submit">搜索</button>
        </form>
        
        <c:choose>
            <c:when test="${not empty pageResult.rows}">
                <div class="book-table">
                    <table>
                        <thead>
                            <tr>
                                <th>图书名称</th>
                                <th>作者</th>
                                <th>出版社</th>
                                <th>ISBN</th>
                                <th>价格</th>
                                <th>状态</th>
                                <th>操作</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${pageResult.rows}" var="book">
                                <tr>
                                    <td>${book.name}</td>
                                    <td>${book.author}</td>
                                    <td>${book.press}</td>
                                    <td>${book.isbn}</td>
                                    <td>￥${book.price}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${book.status == '0'}">
                                                <span class="book-status status-available">可借阅</span>
                                            </c:when>
                                            <c:when test="${book.status == '1'}">
                                                <span class="book-status status-borrowed">已借出</span>
                                            </c:when>
                                            <c:when test="${book.status == '2'}">
                                                <span class="book-status status-returning">归还中</span>
                                            </c:when>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <c:if test="${book.status == '0'}">
                                            <button class="btn btn-primary" onclick="borrowBook(${book.id}, '${book.name}')">借阅</button>
                                        </c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                
                <div class="pagination">
                    <c:if test="${pageNum > 1}">
                        <a href="${gourl}?pageNum=${pageNum - 1}&name=${search.name}&author=${search.author}&press=${search.press}">上一页</a>
                    </c:if>
                    <a class="active">${pageNum}</a>
                    <c:if test="${pageResult.rows.size() >= 10}">
                        <a href="${gourl}?pageNum=${pageNum + 1}&name=${search.name}&author=${search.author}&press=${search.press}">下一页</a>
                    </c:if>
                </div>
            </c:when>
            <c:otherwise>
                <div class="no-data">暂无图书数据</div>
            </c:otherwise>
        </c:choose>
    </div>

    <script>
        function borrowBook(id, name) {
            var borrower = prompt('请输入您的姓名进行借阅图书《' + name + '》:');
            if (borrower && borrower.trim()) {
                var returnTime = prompt('请输入预计归还日期（格式：yyyy-MM-dd）:');
                if (returnTime && returnTime.trim()) {
                    fetch('${pageContext.request.contextPath}/book/borrowBook', {
                        method: 'POST',
                        headers: {
                            'Content-Type': 'application/x-www-form-urlencoded'
                        },
                        body: 'id=' + id + '&borrower=' + encodeURIComponent(borrower) + '&returnTime=' + encodeURIComponent(returnTime)
                    })
                    .then(response => response.json())
                    .then(data => {
                        alert(data.message);
                        if (data.success) {
                            location.reload();
                        }
                    })
                    .catch(error => {
                        console.error('Error:', error);
                        alert('借阅失败，请稍后重试！');
                    });
                }
            }
        }
    </script>
</body>
</html>
