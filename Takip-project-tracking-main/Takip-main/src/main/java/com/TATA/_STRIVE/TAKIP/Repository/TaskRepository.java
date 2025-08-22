package com.TATA._STRIVE.TAKIP.Repository;

import com.TATA._STRIVE.TAKIP.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Integer> {
}
