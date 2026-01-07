package com.app.ToDo.mapper;

import com.app.ToDo.dto.ToDoRequestDto;
import com.app.ToDo.entity.ToDo;
import com.app.ToDo.enumType.Priority;

public class ToDoDtoToEntityMapper {
	
	@SuppressWarnings("unused")
	private ToDo mapToEntity(ToDoRequestDto reqDto) {
		ToDo todo = new ToDo();
		todo.setTitle(reqDto.getTitle());
		todo.setDescription(reqDto.getDescritpion());
		todo.setPriority(Priority.valueOf(reqDto.getPriority()));
		todo.setDueDate(reqDto.getDueDate());
		return todo;
		
	}

}
