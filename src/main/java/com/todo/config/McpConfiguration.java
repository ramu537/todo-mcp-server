package com.todo.config;

import com.todo.mcp.TodoMcpTools;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * MCP Server Configuration for Spring AI 1.0.0-M8
 */
@Configuration
public class McpConfiguration {

    /**
     * Register TODO tools with the MCP server
     */
//    @Bean
//    public ToolCallbackProvider todoToolCallbackProvider(TodoMcpTools todoMcpTools) {
//        return ToolCallbacks.from(todoMcpTools);
//    }

//    @Bean
//    public List<ToolCallback> todoToolCallbackProvider(TodoMcpTools todoMcpTools) {
//        return List.of(ToolCallbacks.from(todoMcpTools));
//    }


    @Bean
    public List<ToolCallback> allToolCallbacks(TodoMcpTools todoMcpTools) {
        return List.of(ToolCallbacks.from(todoMcpTools));
    }
}