package com.todo.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.todo.todolist.entity.Project;

public interface ProjectRepository
        extends JpaRepository<Project,Long> {

}