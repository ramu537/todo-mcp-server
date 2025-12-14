package com.todo.service.impl;

import com.todo.dto.TodoDTO;
import com.todo.exception.ResourceNotFoundException;
import com.todo.model.Todo;
import com.todo.repository.TodoRepository;
import com.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public Todo createTodo(TodoDTO todoDTO) {
        Todo todo = new Todo();
        todo.setTitle(todoDTO.getTitle());
        todo.setDescription(todoDTO.getDescription());
        todo.setStatus("PENDING");
        return todoRepository.save(todo);
    }

    @Override
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    @Override
    public Todo getTodoById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
    }

    @Override
    public Todo markAsCompleted(Long id) {
        Todo todo = getTodoById(id);
        todo.setStatus("COMPLETED");
        return todoRepository.save(todo);
    }

    @Override
    public List<Todo> getCompletedTodos() {
        return todoRepository.findByStatus("COMPLETED");
    }

    @Override
    public List<Todo> getPendingTodos() {
        return todoRepository.findByStatus("PENDING");
    }

    @Override
    public void deleteTodo(Long id) {
        Todo todo = getTodoById(id);
        todoRepository.delete(todo);
    }

    @Override
    public Todo updateTodo(Long id, TodoDTO todoDTO) {
        Todo todo = getTodoById(id);
        todo.setTitle(todoDTO.getTitle());
        todo.setDescription(todoDTO.getDescription());
        return todoRepository.save(todo);
    }
}
