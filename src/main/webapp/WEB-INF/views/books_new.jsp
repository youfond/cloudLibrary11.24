<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>云图书馆 - 最新图书</title>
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
        .book-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
            gap: 20px;
        }
        .book-card {
            background: white;
            border-radius: 10px;
            padding: 20px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            transition: transform 0.3s, box-shadow 0.3s;
        }
        .book-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 5px 20px rgba(0,0,0,0.15);
        }
        .book-title {
            font-size: 18px;
            color: #333;
            margin-bottom: 10px;
            font-weight: bold;
        }
        .book-info {
            color: #666;
            font-size: 14px;
            margin-bottom: 8px;
        }
        .book-status {
            display: inline-block;
            padding: 4px 12px;
            border-radius: 15px;
            font-size: 12px;
            margin-top: 10px;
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
            padding: 8px 16px;
            border-radius: 5px;
            text-decoration: none;
            font-size: 14px;
            margin-top: 10px;
            cursor: pointer;
            border: none;
        }
        .btn-primary {
            background: #667eea;
            color: white;
        }
        .btn-primary:hover {
            background: #5a6fd6;
        }
        .pagination {
            display: flex;
            justify-content: center;
            gap: 10px;
            margin-top: 30px;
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
        <h2 class="page-title">最新上架图书</h2>
        
        <c:choose>
            <c:when test="${not empty pageResult.rows}">
                <div class="book-grid">
                    <c:forEach items="${pageResult.rows}" var="book">
                        <div class="book-card">
                            <div class="book-title">${book.name}</div>
                            <div class="book-info">作者：${book.author}</div>
                            <div class="book-info">出版社：${book.press}</div>
                            <div class="book-info">ISBN：${book.isbn}</div>
                            <div class="book-info">价格：￥${book.price}</div>
                            <c:choose>
                                <c:when test="${book.status == '0'}">
                                    <span class="book-status status-available">可借阅</span>
                                    <button class="btn btn-primary" onclick="borrowBook(${book.id}, '${book.name}')">借阅</button>
                                </c:when>
                                <c:when test="${book.status == '1'}">
                                    <span class="book-status status-borrowed">已借出</span>
                                </c:when>
                                <c:when test="${book.status == '2'}">
                                    <span class="book-status status-returning">归还中</span>
                                </c:when>
                            </c:choose>
                        </div>
                    </c:forEach>
                </div>
                
                <div class="pagination">
                    <c:if test="${pageNum > 1}">
                        <a href="${pageContext.request.contextPath}/book/selectNewBooks?pageNum=${pageNum - 1}">上一页</a>
                    </c:if>
                    <a class="active">${pageNum}</a>
                    <c:if test="${pageResult.rows.size() >= 5}">
                        <a href="${pageContext.request.contextPath}/book/selectNewBooks?pageNum=${pageNum + 1}">下一页</a>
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
