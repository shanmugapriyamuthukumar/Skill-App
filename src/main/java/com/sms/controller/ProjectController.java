package com.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sms.model.Project;
import com.sms.repository.ProjectRepository;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

@Autowired
ProjectRepository repo;

@PostMapping
public Project createProject(@RequestBody Project project){
return repo.save(project);
}

@GetMapping
public List<Project> getProjects(){
return repo.findAll();
}

}