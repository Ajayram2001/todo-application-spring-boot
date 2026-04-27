package com.todo.todolist.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.todo.todolist.entity.Project;
import com.todo.todolist.repository.ProjectRepository;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectRepository repo;

    @PostMapping
    public Project createProject(
            @RequestBody Project p){

        return repo.save(p);
    }

    @GetMapping
    public List<Project> getProjects(){
        return repo.findAll();
    }
}