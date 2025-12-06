<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>云图书馆 - 我的借阅</title>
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
        .btn-warning {
            background: #f39c12;
            color: white;
        }
        .btn-success {
            background: #27ae60;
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
        <h2 class="page-title">我的借阅</h2>
        
        <form class="search-form" action="${pageContext.request.contextPath}/book/searchBorrowed" method="get">
            <input type="text" name="name" placeholder="图书名称" value="${search.name}">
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
                                <th>ISBN</th>
                                <th>借阅人</th>
                                <th>借阅时间</th>
                                <th>预计归还</th>
                                <th>状态</th>
                                <th>操作</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${pageResult.rows}" var="book">
                                <tr>
                                    <td>${book.name}</td>
                                    <td>${book.author}</td>
                                    <td>${book.isbn}</td>
                                    <td>${book.borrower}</td>
                                    <td>${book.borrowTime}</td>
                                    <td>${book.returnTime}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${book.status == '1'}">
                                                <span class="book-status status-borrowed">借阅中</span>
                                            </c:when>
                                            <c:when test="${book.status == '2'}">
                                                <span class="book-status status-returning">归还待确认</span>
                                            </c:when>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <c:if test="${book.status == '1'}">
                                            <button class="btn btn-warning" onclick="returnBook('${book.id}')">归还</button>
                                        </c:if>
                                        <c:if test="${book.status == '2' && sessionScope.USER_SESSION.role == 'ADMIN'}">
                                            <button class="btn btn-success" onclick="confirmReturn('${book.id}')">确认归还</button>
                                        </c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                
                <div class="pagination">
                    <c:if test="${pageNum > 1}">
                        <a href="${gourl}?pageNum=${pageNum - 1}&name=${search.name}">上一页</a>
                    </c:if>
                    <a class="active">${pageNum}</a>
                    <c:if test="${pageResult.rows.size() >= 10}">
                        <a href="${gourl}?pageNum=${pageNum + 1}&name=${search.name}">下一页</a>
                    </c:if>
                </div>
            </c:when>
            <c:otherwise>
                <div class="no-data">暂无借阅记录</div>
            </c:otherwise>
        </c:choose>
    </div>

    <script>
        function returnBook(id) {
            if (confirm('确定要归还这本书吗？')) {
                fetch('${pageContext.request.contextPath}/book/returnBook?id=' + id, {
                    method: 'GET'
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
                    alert('操作失败，请稍后重试！');
                });
            }
        }

        function confirmReturn(id) {
            if (confirm('确认已收到归还的图书吗？')) {
                fetch('${pageContext.request.contextPath}/book/returnConfirm?id=' + id, {
                    method: 'GET'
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
                    alert('操作失败，请稍后重试！');
                });
            }
        }
    </script>
</body>
</html>
