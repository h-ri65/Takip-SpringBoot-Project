package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Client;
import com.TATA._STRIVE.TAKIP.Entity.Project;
import com.TATA._STRIVE.TAKIP.Service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectController {
    @Autowired
    private ProjectService service;

    @PreAuthorize("hasAnyRole('CEO','MANAGER','EMPLOYEE')")
    @GetMapping
    public ResponseEntity<List<Project>> getAll()
    {
       return ResponseEntity.ok(service.getAll());
    }
    @PreAuthorize("hasAnyRole('CEO','MANAGER','EMPLOYEE')")
    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getById(@PathVariable Integer projectId)
    {
        return ResponseEntity.ok(service.getById(projectId));
    }
    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @PostMapping
    public ResponseEntity<Project> create(@RequestBody Project project)
    {
        return ResponseEntity.ok(service.create(project));
    }
    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @PutMapping("/{projectId}")
    public Project update(@PathVariable Integer projectId, @RequestBody Project project)
    {
        return service.update(projectId,project);
    }
    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @DeleteMapping("/{projectId}")
    public ResponseEntity<Project> delete(@PathVariable Integer id)
    {
    return     ResponseEntity.ok(service.delete(id));
    }
}



