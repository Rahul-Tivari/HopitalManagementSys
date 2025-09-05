package com.example.HMS_Demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.HMS_Demo.entity.HMS;

@Repository
public interface HMS_Repository extends JpaRepository<HMS, Long>{

}
