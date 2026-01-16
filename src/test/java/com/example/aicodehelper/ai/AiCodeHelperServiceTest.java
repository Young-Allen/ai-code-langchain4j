package com.example.aicodehelper.ai;

import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import com.example.aicodehelper.ai.AiCodeHelperService;


class AiCodeHelperServiceTest {
    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @Test
    void chatWithReport() {
        UserMessage userMessage = UserMessage.from("你好, 我叫Shadow,学习编程两年半，请你帮我制定学习报告");
        AiCodeHelperService.Report report = aiCodeHelperService.chatWithReport(userMessage);
        System.out.println(report);
    }
}