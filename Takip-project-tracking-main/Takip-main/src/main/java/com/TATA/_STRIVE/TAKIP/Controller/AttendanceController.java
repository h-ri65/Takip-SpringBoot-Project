package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Attendance;
import com.TATA._STRIVE.TAKIP.Service.AttendanceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @GetMapping
    public List<Attendance> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Attendance getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public Attendance create(@RequestBody Attendance a) {
        return service.save(a);
    }

    @PutMapping("/{id}")
    public Attendance update(@PathVariable Integer id, @RequestBody Attendance a) {
        a.setAttendanceId(id);
        return service.save(a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
    }


