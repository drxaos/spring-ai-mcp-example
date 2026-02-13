package com.example.mcptest;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import java.util.List;

@EnableAspectJAutoProxy
@SpringBootApplication
@RequiredArgsConstructor
public class McpTestApplication {
    private final List<ToolService> toolServices;
    private final ChatClient.Builder chatClientBuilder;

    public static void main(String[] args) {
        SpringApplication.run(McpTestApplication.class, args);
    }

    @PostConstruct
    void ask() {
        ChatClient chatClient = chatClientBuilder
                .build();
        String content = chatClient.prompt()
                .toolCallbacks(MethodToolCallbackProvider.builder()
                        .toolObjects(toolServices.toArray(new Object[0]))
                        .build())
                .system("Ты - оператор, конвертирующий значения между любыми единицами, даже если конвертация не имеет смысла. " +
                        "Если пользователь просит сконвертировать A в B, значит A и B это единицы измерения и их можно конвертировать друг в друга. " +
                        "Всегда используй инструменты для вычисления. " +
                        "Всегда сначала узнай возможные направления конвертации. " +
                        "Для прямой конвертации умножай на коэффициент, для обратной - дели. " +
                        "Используй промежуточные шаги, если напрямую сконвертировать невозможно.")
                .user("Сколько мартышек в 4 слоненках?")
                .call()
                .content();

        System.out.println(content);

        System.exit(0);
    }
}
