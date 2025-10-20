package com.example.learnsmoothroad.v1.service;

import com.example.learnsmoothroad.v1.vo.UserInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.learnsmoothroad.v1.common.Result;
import com.example.learnsmoothroad.v1.dto.UserLogin;
import com.example.learnsmoothroad.v1.dto.UserRegister;
import com.example.learnsmoothroad.v1.entity.User;
import jakarta.mail.MessagingException;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author author
 * @since 2025-10-20
 */
public interface IUserService extends IService<User> {
    /**
     * 用户注册的表
     *
     * @param user 用户注册的信息
     * @return 返回注册成功或者失败 int
     * @throws MessagingException 抛出验证码发送失败的错误
     */
    int register(UserRegister user) throws MessagingException;


    /**
     * 用户登录的接口
     *
     * @param user 用户登录的信息
     * @return 返回UserInfo result
     */
    Result<UserInfo> login(UserLogin user);

    /**
     * 管理员添加老师的接口
     *
     * @param users  用户对象
     * @return the result
     */
    Result<String> addTeacher(User users);

    /**
     * 忘记密码，通过邮箱验证重置密码
     * @param email 用户邮箱
     * @param code 验证码
     * @param newPassword 新密码
     * @return 重置结果
     */
    Result<String> forgotPassword(String email, String code, String newPassword) throws MessagingException;

    /**
     * 修改密码
     * @param oldPassword 原密码
     * @param newPassword 新密码
     * @return 修改结果
     */
    Result<String> changePassword(String oldPassword, String newPassword);

    Result<UserInfo> getUserInfo();

}
