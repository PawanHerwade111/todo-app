package com.app.ToDo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.ToDo.dto.ToDoRequestDto;
import com.app.ToDo.dto.ToDoResponseDto;
import com.app.ToDo.service.ToDoService;

@RestController
@RequestMapping("/api/todos")
public class ToDoController {
	
	@Autowired
	private ToDoService service;

	@PostMapping("/create")
	public ToDoResponseDto createToDo(@RequestBody ToDoRequestDto reqDto) {
		return service.createToDoRecord(reqDto);
	}
	
	@GetMapping("/getAll")
	public List<ToDoResponseDto> getAllToDo(){
		return service.getAllToDos();
		
	}
	
	@DeleteMapping("/{id}")
	public void deleteTodo(@PathVariable Long id) {
		service.deleteById(id);
	}
	
	@PatchMapping("/{id}/complete")
	public ToDoResponseDto complete(@PathVariable Long id) {
		return service.markAsComplete(id);
		
	}
}
