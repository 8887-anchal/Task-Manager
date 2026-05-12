package com.taskmanager.Taskmanager.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private boolean completed;
    private LocalDate dueDate;   // ← add this

    // Getters
    public Long getId()              { return id; }
    public String getTitle()         { return title; }
    public boolean isCompleted()     { return completed; }
    public LocalDate getDueDate()    { return dueDate; }   // ← add this

    // Setters
    public void setId(Long id)            { this.id = id; }
    public void setTitle(String title)    { this.title = title; }
    public void setCompleted(boolean c)   { this.completed = c; }
    public void setDueDate(LocalDate d)   { this.dueDate = d; }   // ← add this
}