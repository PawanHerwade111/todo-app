package com.app.ToDo.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ToDoRequestDto {

	private String title;
	private String descritpion;
	private String priority;
	private LocalDate dueDate;
}
