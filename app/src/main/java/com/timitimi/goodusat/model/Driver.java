package com.timitimi.goodusat.model;

public class Driver {
    private int id;
    private String nama;
    private String kendaraan;
    private String nomorHP;
    private String status; // Online atau Offline

    // Konstruktor
    public Driver() {}

    public Driver(int id, String nama, String kendaraan, String nomorHP, String status) {
        this.id = id;
        this.nama = nama;
        this.kendaraan = kendaraan;
        this.nomorHP = nomorHP;
        this.status = status;
    }

    // Constructor untuk data baru (tanpa ID)
    public Driver(String nama, String kendaraan, String nomorHP, String status) {
        this.nama = nama;
        this.kendaraan = kendaraan;
        this.nomorHP = nomorHP;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getKendaraan() { return kendaraan; }
    public void setKendaraan(String kendaraan) { this.kendaraan = kendaraan; }
    public String getNomorHP() { return nomorHP; }
    public void setNomorHP(String nomorHP) { this.nomorHP = nomorHP; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}