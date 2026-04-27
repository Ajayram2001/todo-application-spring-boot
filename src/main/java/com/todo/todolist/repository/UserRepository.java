package com.todo.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.todo.todolist.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}