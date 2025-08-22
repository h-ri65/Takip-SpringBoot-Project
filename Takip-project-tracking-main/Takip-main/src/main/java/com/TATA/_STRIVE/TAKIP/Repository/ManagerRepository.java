package com.TATA._STRIVE.TAKIP.Repository;

import com.TATA._STRIVE.TAKIP.Entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ManagerRepository extends JpaRepository<Manager,Integer> {
}
