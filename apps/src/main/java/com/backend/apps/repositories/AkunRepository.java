package com.backend.apps.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.apps.models.Akun;

@Repository
public interface AkunRepository extends JpaRepository<Akun, Integer>{
    
}
