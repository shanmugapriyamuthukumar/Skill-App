package com.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sms.model.Project;

public interface ProjectRepository extends JpaRepository<Project,Long>{

}