package com.employee.project.service.impl;

import com.employee.project.entity.Project;
import com.employee.project.repository.ProjectRepository;
import com.employee.project.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public Project getProjectById(Long id) {
        return projectRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project updateProject(Long id, Project project) {
       Project project1= getProjectById(id);
       project1.setProjectName(project.getProjectName());
       return projectRepository.save(project1);
    }

    @Override
    public void deleteProject(Long id) {
    projectRepository.deleteById(id);
    }
}
