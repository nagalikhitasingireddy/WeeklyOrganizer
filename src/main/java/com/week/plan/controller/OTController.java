package com.week.plan.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.week.plan.dto.OrganizerTaskRequest;
import com.week.plan.dto.OrganizerTaskResponse;
import com.week.plan.service.OrganizerService;

@Controller
@RequestMapping("/page")
public class OTController {

    @Autowired
    private OrganizerService service;

    @GetMapping("/index")
    public String loadHomePage(Model model) {

        List<String> days = Arrays.asList(
                "Monday", "Tuesday", "Wednesday",
                "Thursday", "Friday", "Saturday", "Sunday"
        );

        List<OrganizerTaskResponse> tasks = service.getAllOrganizerTasks();

        model.addAttribute("days", days);
        model.addAttribute("tasks", tasks);
        model.addAttribute("newTask", new OrganizerTaskRequest());

        return "home";
    }

    @PostMapping("/addTask")
    public String addTask(@ModelAttribute("newTask") OrganizerTaskRequest request) {

        service.createOrganizerTask(request);

        return "redirect:/page/index";
    }
}
