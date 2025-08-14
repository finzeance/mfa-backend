package com.backend.apps.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.apps.models.Nasabah;

@Repository
public interface NasabahRepository extends JpaRepository<Nasabah, Integer>{
    
    
}
