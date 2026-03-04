package com.ai.demo.util;

import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

/**
 * 文本分块工具
 */
@Component
public class TextSplitter {
    /**
     * 文本分块
     * @param text 原始文本
     * @param chunkSize 块大小
     * @param overlap 重叠长度
     */
    public List<String> split(String text, int chunkSize, int overlap) {
        List<String> chunks = new ArrayList<>();
        if (StrUtil.isBlank(text)) {
            return chunks;
        }

        // 清理空白字符
        text = text.replaceAll("\\s+", " ").trim();
        int textLength = text.length();

        // 分块逻辑
        int start = 0;
        while (start < textLength) {
            int end = Math.min(start + chunkSize, textLength);
            String chunk = text.substring(start, end);
            chunks.add(chunk);

            // 重叠处理（避免上下文断裂）
            start += chunkSize - overlap;
            if (start >= textLength) {
                break;
            }
        }

        return chunks;
    }
}