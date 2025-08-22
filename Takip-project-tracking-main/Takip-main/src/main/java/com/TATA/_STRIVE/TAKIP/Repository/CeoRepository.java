package com.TATA._STRIVE.TAKIP.Repository;

import com.TATA._STRIVE.TAKIP.Entity.Ceo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CeoRepository extends JpaRepository<Ceo,Integer> {
}
