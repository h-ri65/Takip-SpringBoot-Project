package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Project;
import com.TATA._STRIVE.TAKIP.Repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProjectService {
    @Autowired
    private  ProjectRepository projectRepository;

    public List<Project> getAll()
    {
        return projectRepository.findAll();
    }
    public Project getById(Integer projectId)
    {
        return projectRepository.findById(projectId).orElse(null);
    }



    public Project create(Project project)
    {
        return projectRepository.save(project);

    }


    public Project delete(Integer projectId)
    {
        Project project=projectRepository.findById(projectId).orElse(null);
        if(project!=null)
        {
            projectRepository.delete(project);
        }
        return project;
    }

    public Project update(Integer projectId, Project project)
    {
        Project project1=projectRepository.findById(projectId).orElse(null);
        project1.setName(project.getName());
        project1.setDescription(project.getDescription());
        return projectRepository.save(project);
    }
}

