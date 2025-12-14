package com.todo.service;

import com.todo.dto.TodoDTO;
import com.todo.model.Todo;

import java.util.List;

public interface TodoService {

    Todo createTodo(TodoDTO todoDTO);

    List<Todo> getAllTodos();

    Todo getTodoById(Long id);

    Todo markAsCompleted(Long id);

    List<Todo> getCompletedTodos();

    List<Todo> getPendingTodos();

    void deleteTodo(Long id);

    Todo updateTodo(Long id, TodoDTO todoDTO);
}
