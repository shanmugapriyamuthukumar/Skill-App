package com.sms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sms.model.ProjectRequiredSkill;

public interface ProjectRequiredSkillRepository extends JpaRepository<ProjectRequiredSkill,Long>{

List<ProjectRequiredSkill> findByProjectId(Long projectId);

}