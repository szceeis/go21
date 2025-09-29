package com.timitimi.goodusat.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.timitimi.goodusat.model.Driver;
import com.timitimi.goodusat.model.Perjalanan;

import java.util.ArrayList;
import java.util.List;

public class DataBaseHelper extends SQLiteOpenHelper {

    // Konfigurasi Database - WAJIB DINAIKKAN JIKA ADA PERUBAHAN SKEMA
    private static final int DATABASE_VERSION = 3; // <--- Pastikan Versi 3
    private static final String DATABASE_NAME = "go21db";

    // Nama Tabel
    private static final String TABLE_DRIVER = "driver";
    private static final String TABLE_PERJALANAN = "perjalanan";
    private static final String TABLE_USER = "user"; // Tabel User Baru

    // Kolom Tabel Driver
    private static final String KEY_ID = "id";
    private static final String KEY_NAMA = "nama";
    private static final String KEY_KENDARAAN = "kendaraan";
    private static final String KEY_NOMOR_HP = "nomorHP";
    private static final String KEY_STATUS = "status";

    // Kolom Tabel Perjalanan
    private static final String KEY_TRIP_ID = "id";
    private static final String KEY_TRIP_DRIVER_ID = "driver_id";
    private static final String KEY_TRIP_TANGGAL = "tanggal";
    private static final String KEY_TRIP_TUJUAN = "tujuan";
    private static final String KEY_TRIP_RATING = "rating";

    // Kolom Tabel User
    private static final String KEY_USER_ID = "id";
    private static final String KEY_USER_EMAIL = "email";
    private static final String KEY_USER_PASSWORD = "password";

    // KONSTRUKTOR
    public DataBaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // METODE WAJIB 1: Membuat tabel saat database dibuat pertama kali
    @Override
    public void onCreate(SQLiteDatabase db) {
        // 1. Membuat Tabel Driver
        String CREATE_DRIVER_TABLE = "CREATE TABLE " + TABLE_DRIVER + "("
                + KEY_ID + " INTEGER PRIMARY KEY,"
                + KEY_NAMA + " TEXT,"
                + KEY_KENDARAAN + " TEXT,"
                + KEY_NOMOR_HP + " TEXT,"
                + KEY_STATUS + " TEXT" + ")";
        db.execSQL(CREATE_DRIVER_TABLE);

        // 2. Membuat Tabel Perjalanan
        String CREATE_PERJALANAN_TABLE = "CREATE TABLE " + TABLE_PERJALANAN + "("
                + KEY_TRIP_ID + " INTEGER PRIMARY KEY,"
                + KEY_TRIP_DRIVER_ID + " INTEGER,"
                + KEY_TRIP_TANGGAL + " TEXT,"
                + KEY_TRIP_TUJUAN + " TEXT,"
                + KEY_TRIP_RATING + " REAL" + ")";
        db.execSQL(CREATE_PERJALANAN_TABLE);

        // 3. Membuat Tabel User (BARU UNTUK REGIS/LOGIN)
        String CREATE_USER_TABLE = "CREATE TABLE " + TABLE_USER + "("
                + KEY_USER_ID + " INTEGER PRIMARY KEY,"
                + KEY_USER_EMAIL + " TEXT UNIQUE,"
                + KEY_USER_PASSWORD + " TEXT" + ")";
        db.execSQL(CREATE_USER_TABLE);
    }

    // METODE WAJIB 2: Dipanggil saat DATABASE_VERSION dinaikkan
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Hapus semua tabel lama jika upgrade, lalu buat ulang
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DRIVER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PERJALANAN);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        onCreate(db);
    }

    // --- CRUD Operations Driver ---

    // 1. CREATE: Tambah Driver Baru (FIXES addDriver error)
    public void addDriver(Driver driver) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAMA, driver.getNama());
        values.put(KEY_KENDARAAN, driver.getKendaraan());
        values.put(KEY_NOMOR_HP, driver.getNomorHP());
        values.put(KEY_STATUS, driver.getStatus());
        db.insert(TABLE_DRIVER, null, values);
        db.close();
    }

    // 2. READ: Ambil Semua Driver (Dipakai di MainActivity)
    public List<Driver> getAllDrivers() {
        List<Driver> driverList = new ArrayList<Driver>();
        String selectQuery = "SELECT * FROM " + TABLE_DRIVER;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Driver driver = new Driver();
                driver.setId(Integer.parseInt(cursor.getString(0)));
                driver.setNama(cursor.getString(1));
                driver.setKendaraan(cursor.getString(2));
                driver.setNomorHP(cursor.getString(3));
                driver.setStatus(cursor.getString(4));
                driverList.add(driver);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return driverList;
    }

    // 3. UPDATE: Update Driver (FIXES updateDriver error)
    public int updateDriver(Driver driver) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAMA, driver.getNama());
        values.put(KEY_KENDARAAN, driver.getKendaraan());
        values.put(KEY_NOMOR_HP, driver.getNomorHP());
        values.put(KEY_STATUS, driver.getStatus());

        return db.update(TABLE_DRIVER, values, KEY_ID + " = ?",
                new String[] { String.valueOf(driver.getId()) });
    }

    // 4. DELETE: Hapus Driver
    public void deleteDriver(Driver driver) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_DRIVER, KEY_ID + " = ?",
                new String[] { String.valueOf(driver.getId()) });
        db.close();
    }

    // --- CRUD Operations Perjalanan (Trip) ---

    // 1. CREATE: Tambah Perjalanan Baru (Dipanggil dari AddTripActivity)
    public void addPerjalanan(Perjalanan perjalanan) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_TRIP_DRIVER_ID, perjalanan.getDriverId());
        values.put(KEY_TRIP_TANGGAL, perjalanan.getTanggal());
        values.put(KEY_TRIP_TUJUAN, perjalanan.getTujuan());
        values.put(KEY_TRIP_RATING, perjalanan.getRating());
        db.insert(TABLE_PERJALANAN, null, values);
        db.close();
    }

    // 2. READ: Ambil Rata-rata Rating Driver (FIXES getAverageRating error)
    public float getAverageRating(int driverId) {
        SQLiteDatabase db = this.getReadableDatabase();
        float averageRating = 0.0f;

        String selectQuery = "SELECT AVG(" + KEY_TRIP_RATING + ") FROM " + TABLE_PERJALANAN
                + " WHERE " + KEY_TRIP_DRIVER_ID + " = " + driverId;

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            averageRating = cursor.getFloat(0);
        }

        cursor.close();
        db.close();

        return averageRating;
    }

    // --- FITUR BARU: LOGIN & REGISTRASI (SQLite) ---

    // 1. CREATE: Registrasi User Baru
    public boolean registerUser(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_USER_EMAIL, email);
        values.put(KEY_USER_PASSWORD, password);

        long result = db.insert(TABLE_USER, null, values);
        db.close();

        return result != -1; // True jika berhasil
    }

    // 2. READ: Verifikasi Login User
    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = KEY_USER_EMAIL + " = ? AND " + KEY_USER_PASSWORD + " = ?";
        String[] selectionArgs = {email, password};

        Cursor cursor = db.query(TABLE_USER, null, selection, selectionArgs,
                null, null, null);

        int cursorCount = cursor.getCount();
        cursor.close();
        db.close();

        return cursorCount > 0;
    }
}