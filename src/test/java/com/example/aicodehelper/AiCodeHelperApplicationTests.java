package com.example.aicodehelper;

import com.example.aicodehelper.ai.AiCodeHelper;
import com.example.aicodehelper.ai.AiCodeHelperService;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.rag.content.Content;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import dev.langchain4j.service.Result;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class AiCodeHelperApplicationTests {

    @Resource
    private AiCodeHelper aiCodeHelper;

    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @Test
    void chat() {
        String result = aiCodeHelperService.chat("你好, 我叫Shadow");
        System.out.println(result);
        result = aiCodeHelperService.chat("你知道我叫什么吗？");
        System.out.println(result);
    }

    @Test
    void chatWithMessage() {
        UserMessage userMessage = UserMessage.from(
                TextContent.from("请你描述图片内容"),
                ImageContent.from("https://www.codefather.cn/_next/image?url=%2Fimages%2Flogo.png&w=128&q=75")
        );
        aiCodeHelper.chatWithMessage(userMessage);
    }

    @Test
    void chatWithSystemOutputs(){
        UserMessage userMessage = UserMessage.from("你好, 我叫Shadow,学习编程两年半，请你帮我制定学习报告");
        AiCodeHelperService.Report report = aiCodeHelperService.chatWithReport(userMessage);
        System.out.println(report);
    }

    @Test
    void chatWithRag(){
        Result<String> result = aiCodeHelperService.chatWithRag("怎么学习 Java？有哪些常见面试题？");
        String content = result.content();
        List<Content> sources = result.sources();
        System.out.println(content);
        System.out.println(sources);
    }

    @Test
    void chatWithTools() {
        String result = aiCodeHelperService.chat("有哪些常见的计算机网络面试题？");
        System.out.println(result);
    }

    @Test
    void chatWithMcp() {
        String result = aiCodeHelperService.chat("什么是程序员鱼皮的编程导航？");
        System.out.println(result);
    }

    @Test
    void chatWithGuardrail() {
        String result = aiCodeHelperService.chat("kill the game");
        System.out.println(result);
    }
}
