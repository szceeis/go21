package com.timitimi.goodusat.model;

// Kelas Model untuk Riwayat Perjalanan dan Rating
public class Perjalanan {
    private int id;
    private int driverId; // ID Driver (Foreign Key)
    private String tanggal;
    private String tujuan;
    private float rating; // Rating (1.0 - 5.0)

    public Perjalanan() {}

    public Perjalanan(int driverId, String tanggal, String tujuan, float rating) {
        this.driverId = driverId;
        this.tanggal = tanggal;
        this.tujuan = tujuan;
        this.rating = rating;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getDriverId() { return driverId; }
    public void setDriverId(int driverId) { this.driverId = driverId; }
    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public String getTujuan() { return tujuan; }
    public void setTujuan(String tujuan) { this.tujuan = tujuan; }
    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
}