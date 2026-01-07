package com.app.ToDo.service;

import java.util.List;

import com.app.ToDo.dto.ToDoRequestDto;
import com.app.ToDo.dto.ToDoResponseDto;

public interface ToDoService {
	
	public ToDoResponseDto createToDoRecord(ToDoRequestDto reqDto);
	
	public List<ToDoResponseDto> getAllToDos();
	
	public void deleteById(Long id);
	
	public ToDoResponseDto markAsComplete(Long id);

}
