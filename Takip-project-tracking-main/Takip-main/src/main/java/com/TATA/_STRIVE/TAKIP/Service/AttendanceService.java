package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Attendance;
import com.TATA._STRIVE.TAKIP.Repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository repo;

    public AttendanceService(AttendanceRepository repo) {
        this.repo = repo;
    }

    public List<Attendance> getAll() {
        return repo.findAll();
    }
    public Attendance getById(Integer id) {
        return repo.findById(id).orElse(null);
    }
    public Attendance save(Attendance a) {
        return repo.save(a);
    }
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

