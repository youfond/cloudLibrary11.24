package org.csu.controller;

import org.csu.pojo.User;
import org.csu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.csu.entity.PageResult;
import org.csu.entity.Result;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     */
    @RequestMapping("/login")
    @ResponseBody
    public Result login(User user, HttpServletRequest request) {
        try {
            User u = userService.login(user);
            if (u != null) {
                if ("0".equals(u.getStatus())) {
                    return new Result(false, "该用户已被禁用，请联系管理员！");
                }
                // 登录成功，将用户信息存入session
                request.getSession().setAttribute("USER_SESSION", u);
                return new Result(true, "登录成功！");
            }
            return new Result(false, "用户名或密码错误！");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "登录失败，系统异常！");
        }
    }

    /**
     * 注销登录
     */
    @RequestMapping("/logout")
    public String logout(HttpServletRequest request) {
        try {
            HttpSession session = request.getSession();
            session.invalidate(); // 销毁Session
            return "forward:/admin/login.jsp";
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "系统错误");
            return "forward:/admin/login.jsp";
        }
    }

    /**
     * 跳转到系统后台首页
     */
    @RequestMapping("/toMainPage")
    public String toMainPage() {
        return "main";
    }
}
