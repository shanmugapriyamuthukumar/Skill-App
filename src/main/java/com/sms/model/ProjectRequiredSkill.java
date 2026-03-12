package com.sms.model;

import jakarta.persistence.*;

@Entity
@Table(name="project_required_skills")
public class ProjectRequiredSkill {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private Long projectId;

private Long skillId;

private int requiredLevel;


public ProjectRequiredSkill(){}

public Long getId() {
return id;
}

public void setId(Long id) {
this.id = id;
}

public Long getProjectId() {
return projectId;
}

public void setProjectId(Long projectId) {
this.projectId = projectId;
}

public Long getSkillId() {
return skillId;
}

public void setSkillId(Long skillId) {
this.skillId = skillId;
}

public int getRequiredLevel() {
return requiredLevel;
}

public void setRequiredLevel(int requiredLevel) {
this.requiredLevel = requiredLevel;
}

}