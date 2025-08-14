package com.backend.apps.models;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Nasabah {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nama_lengkap")
    private String namaLengkap;

    @Column(name = "email")
    private String email;

    @Column(name = "tanggal_lahir")
    private Date tanggalLahir;

    @Column(name = "tempat_lahir")
    private String tempatLahir;

    @Column(name = "no_hp")
    private String nomerHp;

    @Column(name = "nik")
    private String nik;

    @Column(name = "alamat")
    private String alamat;

}
