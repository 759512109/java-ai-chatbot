package com.ai.demo.controller;

import com.ai.demo.model.ChatRequest;
import com.ai.demo.service.AiChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai/chat")
@RequiredArgsConstructor
public class AiChatController {
    private final AiChatService aiChatService;

    /**
     * 非流式单轮聊天接口
     * 接口地址：/ai/chat/single
     * 请求方式：POST
     * 请求体：{"question":"用户问题"}
     */
    @PostMapping("/single")
    public String singleChat(@Validated @RequestBody ChatRequest request) {
        // 调用业务层，返回AI回答
        return aiChatService.singleChat(request.getQuestion());
    }
}