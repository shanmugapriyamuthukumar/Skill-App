package com.sms.model;

import jakarta.persistence.*;

@Entity
@Table(name="employee_skills")
public class EmployeeSkill {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private Long userId;

private Long skillId;

private int proficiencyLevel;

private int yearsOfExperience;


public EmployeeSkill(){}


public Long getId() {
return id;
}

public void setId(Long id) {
this.id = id;
}

public Long getUserId() {
return userId;
}

public void setUserId(Long userId) {
this.userId = userId;
}

public Long getSkillId() {
return skillId;
}

public void setSkillId(Long skillId) {
this.skillId = skillId;
}

public int getProficiencyLevel() {
return proficiencyLevel;
}

public void setProficiencyLevel(int proficiencyLevel) {
this.proficiencyLevel = proficiencyLevel;
}

public int getYearsOfExperience() {
return yearsOfExperience;
}

public void setYearsOfExperience(int yearsOfExperience) {
this.yearsOfExperience = yearsOfExperience;
}

}