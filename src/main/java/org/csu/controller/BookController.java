package org.csu.controller;

import com.github.pagehelper.Page;
import org.csu.entity.PageResult;
import org.csu.entity.Result;
import org.csu.pojo.Book;
import org.csu.pojo.User;
import org.csu.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * 查询最新上架的图书
     */
    @RequestMapping("/selectNewBooks")
    public ModelAndView selectNewBooks(Integer pageNum, Integer pageSize) {
        if (pageNum == null) pageNum = 1;
        if (pageSize == null) pageSize = 5;
        
        PageResult pageResult = bookService.selectNewBooks(pageNum, pageSize);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("books_new");
        modelAndView.addObject("pageResult", pageResult);
        modelAndView.addObject("pageNum", pageNum);
        return modelAndView;
    }

    /**
     * 根据ID查询图书
     */
    @RequestMapping("/findById")
    @ResponseBody
    public Result findById(String id) {
        try {
            Book book = bookService.findById(id);
            if (book != null) {
                return new Result(true, "查询图书成功", book);
            }
            return new Result(false, "查询图书失败");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "查询图书失败");
        }
    }

    /**
     * 借阅图书
     */
    @RequestMapping("/borrowBook")
    @ResponseBody
    public Result borrowBook(Book book) {
        try {
            Integer count = bookService.borrowBook(book);
            if (count == 1) {
                return new Result(true, "借阅成功");
            }
            return new Result(false, "借阅失败");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "借阅失败");
        }
    }

    /**
     * 条件查询图书
     */
    @RequestMapping("/search")
    public ModelAndView search(Book book, Integer pageNum, Integer pageSize, HttpServletRequest request) {
        if (pageNum == null) pageNum = 1;
        if (pageSize == null) pageSize = 10;
        
        PageResult pageResult = bookService.search(book, pageNum, pageSize);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("books");
        modelAndView.addObject("pageResult", pageResult);
        modelAndView.addObject("search", book);
        modelAndView.addObject("pageNum", pageNum);
        modelAndView.addObject("gourl", request.getRequestURI());
        return modelAndView;
    }

    /**
     * 新增图书
     */
    @RequestMapping("/addBook")
    @ResponseBody
    public Result addBook(Book book) {
        try {
            Integer count = bookService.addBook(book);
            if (count == 1) {
                return new Result(true, "新增图书成功！");
            }
            return new Result(false, "新增图书失败！");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "新增图书失败！");
        }
    }

    /**
     * 编辑图书
     */
    @RequestMapping("/editBook")
    @ResponseBody
    public Result editBook(Book book) {
        try {
            Integer count = bookService.editBook(book);
            if (count == 1) {
                return new Result(true, "编辑成功！");
            }
            return new Result(false, "编辑失败！");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "编辑失败！");
        }
    }

    /**
     * 查询当前借阅的图书
     */
    @RequestMapping("/searchBorrowed")
    public ModelAndView searchBorrowed(Book book, Integer pageNum, Integer pageSize, HttpServletRequest request) {
        if (pageNum == null) pageNum = 1;
        if (pageSize == null) pageSize = 10;
        
        User user = (User) request.getSession().getAttribute("USER_SESSION");
        PageResult pageResult = bookService.searchBorrowed(book, user, pageNum, pageSize);
        
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("book_borrowed");
        modelAndView.addObject("pageResult", pageResult);
        modelAndView.addObject("search", book);
        modelAndView.addObject("pageNum", pageNum);
        modelAndView.addObject("gourl", request.getRequestURI());
        return modelAndView;
    }

    /**
     * 归还图书
     */
    @RequestMapping("/returnBook")
    @ResponseBody
    public Result returnBook(String id, HttpSession session) {
        User user = (User) session.getAttribute("USER_SESSION");
        try {
            boolean flag = bookService.returnBook(id, user);
            if (!flag) {
                return new Result(false, "还书失败！");
            }
            return new Result(true, "还书确认中，请先到行政中心还书！");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "还书失败！");
        }
    }

    /**
     * 归还确认
     */
    @RequestMapping("/returnConfirm")
    @ResponseBody
    public Result returnConfirm(String id) {
        try {
            Integer count = bookService.returnConfirm(id);
            if (count == 1) {
                return new Result(true, "确认成功！");
            }
            return new Result(false, "确认失败！");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "确认失败！");
        }
    }
}