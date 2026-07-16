package com.example.Keuangan;

import jakarta.persistence.*;

@Entity
public class Transaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String keterangan;
    private double jumlah;
    private String jenis;
    private String tanggal;

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getKeterangan(){
        return keterangan;
    }
    public void setKeterangan(String keterangan){
        this.keterangan = keterangan;
    }

    public double getJumlah(){
        return jumlah;
    }
    public void setJumlah(double jumlah){
        this.jumlah = jumlah;
    }

    public String getJenis(){
        return jenis;
    }
    public void setJenis(String jenis){
        this.jenis = jenis;
    }

    public String getTanggal(){
        return tanggal;
    }
    public void setTanggal(String tanggal){
        this.tanggal = tanggal;
    }
}