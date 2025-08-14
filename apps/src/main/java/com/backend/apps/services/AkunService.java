package com.backend.apps.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.backend.apps.models.Akun;
import com.backend.apps.repositories.AkunRepository;

@Service
public class AkunService {
    
    private AkunRepository akunRepository;

    public List<Akun> getAll(){
        return akunRepository.findAll();
    }

    public Akun getById(Integer id){
        return akunRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Akun dengan id "+id+ " tidak ditemukan"));
    }

    public Akun create(Akun akun){
        return akunRepository.save(akun);
    }

    public Akun delete(Integer id){
        Akun akun = getById(id);
        akunRepository.delete(akun);
        return akun;
    }
}
