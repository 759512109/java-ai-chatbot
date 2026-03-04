package com.ai.demo.model;

import lombok.Data;
/*
import javax.validation.constraints.NotBlank;
*/
import jakarta.validation.constraints.NotBlank; // 注意包名：SpringBoot 3用jakarta，2用javax

// 聊天请求模型（接收前端传入的问题）
@Data
public class ChatRequest {
    @NotBlank(message = "问题不能为空")
    private String question; // 前端传入的问题
}


