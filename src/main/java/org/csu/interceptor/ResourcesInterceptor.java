package org.csu.interceptor;

import org.csu.pojo.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Arrays;
import java.util.List;

public class ResourcesInterceptor implements HandlerInterceptor {
    
    private List<String> ignoreUrl;
    
    public void setIgnoreUrl(List<String> ignoreUrl) {
        this.ignoreUrl = ignoreUrl;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("USER_SESSION");
        
        // 获取请求路径
        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();
        String path = uri.substring(contextPath.length());
        
        // 放行静态资源和登录相关请求
        if (path.contains("/css/") || path.contains("/js/") || path.contains("/img/") || 
            path.contains("/admin/login.jsp") || path.contains("/user/login")) {
            return true;
        }
        
        // 检查用户是否登录
        if (user != null) {
            // 如果是管理员，放行所有请求
            if ("ADMIN".equals(user.getRole())) {
                return true;
            }
            // 如果是普通用户，检查访问权限
            if (ignoreUrl != null && ignoreUrl.contains(path)) {
                return true;
            } else {
                request.setAttribute("msg", "您没有权限访问该功能！");
                request.getRequestDispatcher("/admin/login.jsp").forward(request, response);
                return false;
            }
        }
        
        // 未登录，跳转到登录页面
        request.setAttribute("msg", "您还没有登录，请先登录！");
        request.getRequestDispatcher("/admin/login.jsp").forward(request, response);
        return false;
    }
}