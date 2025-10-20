package com.example.learnsmoothroad.v1.dto;

import lombok.Data;
import lombok.ToString;

/**
 * 用户登录表单
 * 
 * @author Mouse
 */
@ToString
@Data
public class UserLogin {
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 密码
     */
    private String password;
    
    /**
     * 图形验证码key（从Redis获取）
     */
    private String captchaKey;
    
    /**
     * 用户输入的图形验证码
     */
    private String captchaCode;
}
