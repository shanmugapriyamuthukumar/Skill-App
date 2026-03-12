package com.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sms.model.EmployeeSkill;
import com.sms.repository.EmployeeSkillRepository;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

@Autowired
EmployeeSkillRepository repo;

@PostMapping("/skills")
public EmployeeSkill addSkill(@RequestBody EmployeeSkill skill){
return repo.save(skill);
}

@GetMapping("/skills")
public List<EmployeeSkill> getSkills(){
return repo.findAll();
}

}