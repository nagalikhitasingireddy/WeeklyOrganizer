package com.week.plan.dto;

import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrganizerTaskResponse {
	
	private String id;
	private String taskName;
	private String taskDescription;
	private String day;
	private String check;
}
