package com.backend.apps.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.backend.apps.models.Nasabah;
import com.backend.apps.repositories.NasabahRepository;

@Service
public class NasabahService {
    
    @Autowired
    private NasabahRepository nasabahRepository;

    public List<Nasabah> getAll(){
        return nasabahRepository.findAll();
    }

    public Nasabah getById(Integer id){
        return nasabahRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nasabah dengan id "+id+ " tidak ditemukan"));
    }

    public Nasabah create(Nasabah nasabah){
        return nasabahRepository.save(nasabah);
    }

    public Nasabah delete(Integer id){
        Nasabah nasabah = getById(id);
        nasabahRepository.delete(nasabah);
        return nasabah;
    }
}
