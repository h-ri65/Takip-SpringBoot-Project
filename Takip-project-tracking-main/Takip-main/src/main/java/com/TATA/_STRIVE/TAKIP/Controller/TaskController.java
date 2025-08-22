package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Task;
import com.TATA._STRIVE.TAKIP.Service.TaskService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<Task> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Task getById(@PathVariable Integer id) { return service.getById(id); }

    @PostMapping
    public Task create(@RequestBody Task t) { return service.save(t); }

    @PutMapping("/{id}")
    public Task update(@PathVariable Integer id, @RequestBody Task t) {
        t.setTaskId(id);
        return service.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

