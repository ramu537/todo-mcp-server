package com.todo.repository;

import com.todo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    // Find all todos by status
    List<Todo> findByStatus(String status);

    // Find todos by title containing (for search functionality)
    List<Todo> findByTitleContainingIgnoreCase(String title);
}
