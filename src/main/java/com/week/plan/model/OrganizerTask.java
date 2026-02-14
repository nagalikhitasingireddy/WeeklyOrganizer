package com.week.plan.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(value="organizer")
public class OrganizerTask {
	@Id
	private String id;
	private String taskName;
	private String taskDescription;
	private String day;
	private String check;
}
