package com.backend.apps.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.apps.models.Akun;
import com.backend.apps.services.AkunService;

@RestController
@RequestMapping("/akun")
public class AkunController {

    @Autowired
    private AkunService akunService;

    @GetMapping
    public List<Akun> getAll() {
        return akunService.getAll();
    }

    @GetMapping("/{id}")
    public Akun getById(@PathVariable Integer id) {
        return akunService.getById(id);
    }

    public Akun create(Akun akun) {
        return akunService.create(akun);
    }

    public Akun delete(Integer id) {
        return akunService.delete(id);
    }
}