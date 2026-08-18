package com.myproject.wanderWise.repository;
import com.myproject.wanderWise.entity.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public interface DestinationRepo extends JpaRepository<Destination, Long> {
    List <Destination> findByCountry(String country);
}

