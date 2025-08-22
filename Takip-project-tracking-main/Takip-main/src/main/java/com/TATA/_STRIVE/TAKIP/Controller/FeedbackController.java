package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Feedback;
import com.TATA._STRIVE.TAKIP.Service.FeedbackService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

private final FeedbackService service;

public FeedbackController(FeedbackService service) {
    this.service = service;
}

@GetMapping
public List<Feedback> getAll()
{
    return service.getAll();
}

@GetMapping("/{id}")
public Feedback getById(@PathVariable Integer id)
{
    return service.getById(id);
}

@PostMapping
public Feedback create(@RequestBody Feedback f)
{
    return service.save(f);
}

@PutMapping("/{id}")
public Feedback update(@PathVariable Integer id, @RequestBody Feedback f) {
    f.setFeedbackId(id);
    return service.save(f);
}

@DeleteMapping("/{id}")
public void delete(@PathVariable Integer id) {
    service.delete(id);
}
}
