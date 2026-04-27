package com.todo.todolist.service;

import com.todo.todolist.entity.Project;
import com.todo.todolist.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.todo.todolist.entity.Task;
import com.todo.todolist.repository.TaskRepository;

@Service
public class TaskService {

    @Autowired
    TaskRepository repo;

    @Autowired
    ProjectRepository projectRepo;

    public Task createTask(Task task, Long projectId){

        Project project =
                projectRepo.findById(projectId)
                        .orElseThrow();

        task.setProject(project);

        return repo.save(task);
    }

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public Task getTaskById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public List<Task> getTasksByProject(Long projectId){
        return repo.findByProjectId(projectId);
    }

    public void deleteTask(Long id) {
        repo.deleteById(id);
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task task = repo.findById(id).orElseThrow();

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setCompleted(updatedTask.isCompleted());

        return repo.save(task);
    }
}