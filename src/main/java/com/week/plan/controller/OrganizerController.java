package com.week.plan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.week.plan.dto.OrganizerTaskRequest;
import com.week.plan.dto.OrganizerTaskResponse;
import com.week.plan.service.OrganizerService;

@RestController
@RequestMapping("/organize/")
public class OrganizerController {

	@Autowired
	private OrganizerService service;
	
	@PostMapping("/")
	public void createOrganizerTask(@RequestBody OrganizerTaskRequest otr) {
		service.createOrganizerTask(otr);
	}
	
	@GetMapping("/getAllOrganizerTasks")
	public List<OrganizerTaskResponse> getAllOrganizerTask(){
		return service.getAllOrganizerTasks();
	}
	
	@PostMapping("/toggle/{id}")
	public void toggleTask(@PathVariable String id) {
	    service.toggleTask(id);
	}

}
