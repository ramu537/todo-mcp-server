package com.todo;

import com.todo.mcp.TodoMcpTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TodoApplication {
	public static void main(String[] args) {
		SpringApplication.run(TodoApplication.class, args);
	}

	@Bean
	public ToolCallbackProvider weatherTools(TodoMcpTools todoMcpTools) {
		return  MethodToolCallbackProvider.builder().toolObjects(todoMcpTools).build();
	}
}
