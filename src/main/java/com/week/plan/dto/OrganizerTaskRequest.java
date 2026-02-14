package com.week.plan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrganizerTaskRequest {

	private String taskName;
	private String taskDescription;
	private String day;
	private String check;
	
}
