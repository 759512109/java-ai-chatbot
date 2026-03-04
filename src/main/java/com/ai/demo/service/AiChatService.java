package com.ai.demo.service;

import com.ai.demo.client.AiChatClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiChatService {
    private final AiChatClient aiChatClient;

    /**
     * 单轮聊天（直接调用AI，不处理上下文）
     * @param question 用户问题
     * @return AI回答
     */
    public String singleChat(String question) {
        // 拼接Prompt（使用周二编写的模板4）
        String prompt = String.format("你是一名智能问答助手，用简洁、准确的语言回答用户问题，不要多余废话，若不知道答案，直接回复'抱歉，无法回答该问题'。问题：%s", question);
        // 调用AI客户端
        return aiChatClient.chat(prompt);
    }
}
