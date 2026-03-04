package com.ai.demo.client;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.io.IOException;

// 大模型API调用客户端（非流式）
@Slf4j
@Component
@RequiredArgsConstructor
public class AiChatClient {
    private final OkHttpClient okHttpClient;

    // 从配置文件读取API信息（后续配置文件会补充）
    @Value("${ai.api.key}")
    private String apiKey;
    @Value("${ai.api.base-url}")
    private String baseUrl;
    @Value("${ai.api.model}")
    private String model;

    /**
     * 非流式聊天（单轮）
     * @param prompt 拼接好的Prompt（包含用户问题）
     * @return AI返回的回答
     */
    public String chat(String prompt) {
        if (StrUtil.isBlank(prompt)) {
            throw new IllegalArgumentException("Prompt不能为空");
        }

        // 1. 构建请求体（按照API文档要求拼接JSON）
        JSONObject requestBody = new JSONObject();
        requestBody.put("model", model);
        requestBody.put("messages", new JSONObject[]{
                new JSONObject().fluentPut("role", "user").fluentPut("content", prompt)
        });
        requestBody.put("temperature", 0.7); // 随机性，0.7适中

        // 2. 构建请求（设置请求地址、请求头、请求体）
        Request request = new Request.Builder()
                .url(baseUrl)
                .addHeader("Content-Type", "application/json")
                .addHeader("Authorization", "Bearer " + apiKey) // 鉴权
                .post(RequestBody.create(
                        requestBody.toJSONString(),
                        MediaType.parse("application/json; charset=utf-8")
                ))
                .build();

        // 3. 发送请求并解析响应
        try {
            long startTime = System.currentTimeMillis();
            Response response = okHttpClient.newCall(request).execute(); // 同步调用（非流式）
            long costTime = System.currentTimeMillis() - startTime;

            if (!response.isSuccessful()) {
                log.error("AI调用失败，状态码：{}，耗时：{}ms", response.code(), costTime);
                throw new RuntimeException("AI接口调用失败：" + response.code());
            }

            String responseBody = response.body().string();
            log.info("AI调用成功，耗时：{}ms，响应：{}", costTime, responseBody);

            // 解析响应，提取AI回答（按照API响应格式解析）
            JSONObject result = JSON.parseObject(responseBody);
            return result.getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")
                    .getString("content");

        } catch (IOException e) {
            log.error("AI调用异常", e);
            throw new RuntimeException("AI接口调用异常", e);
        }
    }
}