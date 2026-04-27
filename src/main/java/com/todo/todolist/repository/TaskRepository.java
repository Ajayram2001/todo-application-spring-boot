package com.todo.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.todo.todolist.entity.Task;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByProjectId(Long projectId);
}