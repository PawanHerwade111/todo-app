package com.app.ToDo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.ToDo.entity.ToDo;

public interface ToDoRepository extends JpaRepository<ToDo, Long>{

}
