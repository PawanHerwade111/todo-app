package com.app.ToDo.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.ToDo.dto.ToDoRequestDto;
import com.app.ToDo.dto.ToDoResponseDto;
import com.app.ToDo.entity.ToDo;
import com.app.ToDo.enumType.Priority;
import com.app.ToDo.repository.ToDoRepository;
import com.app.ToDo.service.ToDoService;

@Service
public class ToDoServiceImpl implements ToDoService {

//	@Autowired
//	private ToDoDtoToEntityMapper entityMapper;

	@Autowired
	private ToDoRepository repository;

	@Override
	public ToDoResponseDto createToDoRecord(ToDoRequestDto reqDto) {
		ToDo todo = mapToEntity(reqDto);
		repository.save(todo);
		return mapToDto(todo);
	}

	private ToDo mapToEntity(ToDoRequestDto reqDto) {
		ToDo todo = new ToDo();
		todo.setTitle(reqDto.getTitle());
		todo.setDescription(reqDto.getDescritpion());
		todo.setPriority(Priority.valueOf(reqDto.getPriority()));
		todo.setDueDate(reqDto.getDueDate());
		return todo;

	}

	private ToDoResponseDto mapToDto(ToDo toDo) {
		ToDoResponseDto resDto = new ToDoResponseDto();
		resDto.setId(toDo.getId());
		resDto.setTitle(toDo.getTitle());
		resDto.setDescription(toDo.getDescription());
		resDto.setDueDate(String.valueOf(toDo.getDueDate()));
		resDto.setCompleted(toDo.isCompleted());
		resDto.setCreatedAt(toDo.getCreateAt().toString());
		resDto.setPriority(toDo.getPriority().toString());
		return resDto;
	}

	@Override
	public List<ToDoResponseDto> getAllToDos() {
		return repository.findAll().stream().map(this::mapToDto).toList();

	}

	@Override
	public void deleteById(Long id) {
		repository.deleteById(id);

	}

	@Override
	public ToDoResponseDto markAsComplete(Long id) {
		ToDo todo = repository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found."));
		todo.setCompleted(true);
		return mapToDto(repository.save(todo));
	}
}
