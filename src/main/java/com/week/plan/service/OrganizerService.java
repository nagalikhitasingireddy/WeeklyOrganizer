package com.week.plan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import com.week.plan.dto.OrganizerTaskRequest;
import com.week.plan.dto.OrganizerTaskResponse;
import com.week.plan.model.OrganizerTask;
import com.week.plan.repository.OrganizerRepository;

@Service
public class OrganizerService {
	@Autowired
	private OrganizerRepository repository;

	public void createOrganizerTask(OrganizerTaskRequest otr) {
		OrganizerTask organizertask=OrganizerTask.builder()
				.taskName(otr.getTaskName())
				.taskDescription(otr.getTaskDescription())
				.day(otr.getDay())
				.check(otr.getCheck())
				.build();
		
		repository.save(organizertask);
	}
	
	public List<OrganizerTaskResponse> getAllOrganizerTasks(){
		List<OrganizerTask> ot=repository.findAll();
		
		return ot.stream().map(this::mapToOrganizeTaskResponse).toList();
	}
	
	public OrganizerTaskResponse mapToOrganizeTaskResponse(OrganizerTask ot) {
		return OrganizerTaskResponse.builder()
				.id(ot.getId())
				.taskName(ot.getTaskName())
				.taskDescription(ot.getTaskDescription())
				.day(ot.getDay())
				.check(ot.getCheck())
				.build();
		
		
	}

	public void toggleTask(String id) {

	    OrganizerTask task = repository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Task not found"));

	    if (task.getCheck() != null && task.getCheck().equalsIgnoreCase("yes")) {
	        task.setCheck("no");
	    } else {
	        task.setCheck("yes");
	    }

	    repository.save(task);
	}

}
