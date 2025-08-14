package com.backend.apps.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.apps.models.Nasabah;
import com.backend.apps.services.NasabahService;

@RestController
@RequestMapping("/nasabah")
public class NasabahController {

    @Autowired
    private NasabahService nasabahService;

    @GetMapping
    public List<Nasabah> getAll() {
        return nasabahService.getAll();
    }

    @GetMapping("/{id}")
    public Nasabah getById(@PathVariable Integer id) {
        return nasabahService.getById(id);
    }

    @PostMapping
    public Nasabah create(@RequestBody Nasabah nasabah) {
        return nasabahService.create(nasabah);
    }

    @DeleteMapping("/{id}") 
    public Nasabah delete(Integer id) {
        return nasabahService.delete(id);
    }

}
