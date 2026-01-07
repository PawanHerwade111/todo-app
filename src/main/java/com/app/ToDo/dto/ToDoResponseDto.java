package com.app.ToDo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ToDoResponseDto {
	
	private Long id;
	private String title;
	private String description;
	private boolean completed;
	private String priority;
	private String dueDate;
	private String createdAt;

}
