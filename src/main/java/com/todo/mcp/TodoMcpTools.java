package com.todo.mcp;

import com.todo.dto.TodoDTO;
import com.todo.model.Todo;
import com.todo.service.TodoService;
import org.springframework.ai.tool.annotation.Tool;  // ← THIS IS THE CORRECT IMPORT
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * MCP Tools for TODO application.
 * Uses @Tool annotation for Spring AI 1.0.0-M8 compatibility.
 */
@Service
public class TodoMcpTools {

    @Autowired
    private TodoService todoService;

    @Tool(description = "Create a new TODO item with a title and optional description. Parameters: title (required), description (optional)")
    public Todo createTodo(String title, String description) {
        TodoDTO todoDTO = new TodoDTO();
        todoDTO.setTitle(title);
        todoDTO.setDescription(description);
        return todoService.createTodo(todoDTO);
    }

    @Tool(description = "Retrieve all TODO items (both pending and completed)")
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    @Tool(description = "Get a specific TODO item by its ID. Parameter: id (required)")
    public Todo getTodoById(Long id) {
        return todoService.getTodoById(id);
    }

    @Tool(description = "Get all TODO items that have been marked as completed")
    public List<Todo> getCompletedTodos() {
        return todoService.getCompletedTodos();
    }

    @Tool(description = "Get all TODO items that are still pending (not completed)")
    public List<Todo> getPendingTodos() {
        return todoService.getPendingTodos();
    }

    @Tool(description = "Mark a TODO item as completed by its ID. Parameter: id (required)")
    public Todo markTodoCompleted(Long id) {
        return todoService.markAsCompleted(id);
    }

    @Tool(description = "Update the title and/or description of an existing TODO item. Parameters: id (required), title (required), description (optional)")
    public Todo updateTodo(Long id, String title, String description) {
        TodoDTO todoDTO = new TodoDTO();
        todoDTO.setTitle(title);
        todoDTO.setDescription(description);
        return todoService.updateTodo(id, todoDTO);
    }

    @Tool(description = "Delete a TODO item by its ID (can delete items with any status). Parameter: id (required)")
    public String deleteTodo(Long id) {
        todoService.deleteTodo(id);
        return "TODO item with ID " + id + " has been successfully deleted";
    }
}