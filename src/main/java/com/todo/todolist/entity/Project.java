package com.todo.todolist.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate createdDate;

    public Long getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public LocalDate getCreatedDate(){
        return createdDate;
    }

    public void setId(Long id){
        this.id=id;
    }
     public void setName(String strname){
        this.name=strname;
     }

    public void setCreatedDate(LocalDate date){
        this.createdDate=date;
    }
}