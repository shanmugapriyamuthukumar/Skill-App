package com.sms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sms.model.EmployeeSkill;

public interface EmployeeSkillRepository extends JpaRepository<EmployeeSkill,Long>{

List<EmployeeSkill> findByUserId(Long userId);

}