package com.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sms.model.Skill;
import com.sms.service.SkillService;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

@Autowired
SkillService service;

@GetMapping
public List<Skill> getSkills(){
return service.getAllSkills();
}

@PostMapping
public Skill addSkill(@RequestBody Skill skill){
return service.addSkill(skill);
}

@PutMapping("/{id}")
public Skill updateSkill(@PathVariable Long id,@RequestBody Skill skill){
return service.updateSkill(id, skill);
}

@DeleteMapping("/{id}")
public void deleteSkill(@PathVariable Long id){
service.deleteSkill(id);
}

}