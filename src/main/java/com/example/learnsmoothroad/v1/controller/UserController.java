package com.example.learnsmoothroad.v1.controller;


import com.example.learnsmoothroad.v1.common.Result;
import com.example.learnsmoothroad.v1.dto.UserLogin;
import com.example.learnsmoothroad.v1.dto.UserRegister;
import com.example.learnsmoothroad.v1.entity.User;
import com.example.learnsmoothroad.v1.service.IUserService;
import com.example.learnsmoothroad.v1.vo.UserInfo;
import jakarta.annotation.Resource;
import jakarta.mail.MessagingException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-10-20
 */
@RestController
@RequestMapping("/v1/user")
public class UserController {
    @Resource
    private IUserService iusersService;


    // 注册接口
    /**
     * 用户注册接口
     *
     * @param user 用户注册信息对象
     * @return 返回注册结果
     * @throws MessagingException 邮件发送异常
     */
    @PostMapping("/register")
    public Result<String> registerUser(@RequestBody UserRegister user) throws MessagingException {
        int flag = iusersService.register(user);
        if (flag == -1) {
            return Result.error("验证码错误");
        } else if (flag == 0) {
            return Result.error("用户已存在");
        }
        return Result.success("注册成功");
    }

    /**
     * 用户登录接口
     *
     * @param userLogin 用户登录信息对象
     * @return 返回登录结果
     */
    @PostMapping("/login")
    public Result<UserInfo> loginUser(@RequestBody UserLogin userLogin) {
        return iusersService.login(userLogin);
    }

    @PostMapping("/add-teacher")
    public Result<String> addTeacher(@RequestBody User users) {
        return iusersService.addTeacher(users);
    }

    @GetMapping("/start")
    public Result<String> start() {
        return Result.success("欢迎使用好助学！！！");
    }

    /**
     * 忘记密码，通过邮箱验证重置密码
     * @return 重置结果
     */
    @PostMapping("/forgot-password")
    public Result<String> forgotPassword(@RequestBody Map<String, String> params) throws MessagingException {
        String email = params.get("email");
        String code = params.get("code");
        String newPassword = params.get("newPassword");

        if (email == null || code == null || newPassword == null) {
            return Result.error("参数不完整");
        }

        return iusersService.forgotPassword(email, code, newPassword);
    }

    /**
     * 修改密码
     * @return 修改结果
     */
    @PostMapping("/change-password")
    public Result<String> changePassword(@RequestBody Map<String, String> params) {
        String oldPassword = params.get("oldPassword");
        String newPassword = params.get("newPassword");

        if (oldPassword == null || newPassword == null) {
            return Result.error("参数不完整");
        }

        return iusersService.changePassword(oldPassword, newPassword);
    }

    /**
     * 获取用户信息
     * @return 用户信息
     */
    @GetMapping("/info")
    public Result<UserInfo> getUserInfo() {
        return iusersService.getUserInfo();
    }

}
