package com.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sms.model.Skill;
import com.sms.repository.SkillRepository;

@Service
public class SkillService {

@Autowired
SkillRepository repo;

public List<Skill> getAllSkills(){
return repo.findAll();
}

public Skill addSkill(Skill skill){
return repo.save(skill);
}

public Skill updateSkill(Long id, Skill skill){

Skill s = repo.findById(id).orElse(null);

if(s!=null){
s.setName(skill.getName());
s.setCategory(skill.getCategory());
return repo.save(s);
}

return null;
}

public void deleteSkill(Long id){
repo.deleteById(id);
}

}