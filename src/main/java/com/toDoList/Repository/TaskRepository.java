package com.toDoList.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toDoList.Entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {}
