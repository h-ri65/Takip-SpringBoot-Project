package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Task;
import com.TATA._STRIVE.TAKIP.Repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAll() {
        return repo.findAll();
    }
    public Task getById(Integer id) {
        return repo.findById(id).orElse(null);
    }
    public Task save(Task t) {
        return repo.save(t);
    }
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
