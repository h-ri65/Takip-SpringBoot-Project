package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Feedback;
import com.TATA._STRIVE.TAKIP.Repository.FeedbackRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository repo;

    public FeedbackService(FeedbackRepository repo) {
        this.repo = repo;
    }

    public List<Feedback> getAll() {
        return repo.findAll();
    }
    public Feedback getById(Integer id) {
        return repo.findById(id).orElse(null);
    }
    public Feedback save(Feedback f) {
        return repo.save(f);
    }
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

