package com.timitimi.goodusat.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.timitimi.goodusat.R;
import com.timitimi.goodusat.database.DataBaseHelper;
import com.timitimi.goodusat.model.Driver;

public class AddEditDriverActivity extends AppCompatActivity {

    private EditText etNama, etKendaraan, etNomorHP;
    private RadioGroup rgStatus;
    private RadioButton rbOnline, rbOffline;
    private Button btnSave;
    private DataBaseHelper dbHelper;

    private boolean isEditMode = false;
    private int driverId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_driver);

        dbHelper = new DataBaseHelper(this);

        // Inisialisasi View
        etNama = findViewById(R.id.et_nama);
        etKendaraan = findViewById(R.id.et_kendaraan);
        etNomorHP = findViewById(R.id.et_nomor_hp);
        rgStatus = findViewById(R.id.rg_status);
        rbOnline = findViewById(R.id.rb_online);
        rbOffline = findViewById(R.id.rb_offline);
        btnSave = findViewById(R.id.btn_save);

        // Cek apakah mode Edit
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("driver_id")) {

            isEditMode = true;
            driverId = extras.getInt("driver_id");
            String nama = extras.getString("nama");
            String kendaraan = extras.getString("kendaraan");
            String nomorHP = extras.getString("nomorHP");
            String status = extras.getString("status");

            // Isi data ke form
            etNama.setText(nama);
            etKendaraan.setText(kendaraan);
            etNomorHP.setText(nomorHP);

            if ("Online".equalsIgnoreCase(status)) {
                rbOnline.setChecked(true);
            } else if ("Offline".equalsIgnoreCase(status)) {
                rbOffline.setChecked(true);
            }

            // Atur judul
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Edit Driver (ID: " + driverId + ")");
            }

        } else {
            // Atur judul untuk mode Tambah
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Tambah Driver Baru");
            }
        }

        // Menggunakan lambda expression yang lebih modern untuk OnClickListener
        btnSave.setOnClickListener(v -> saveDriver());
    }

    // Fungsi untuk menyimpan atau mengupdate driver
    private void saveDriver() {
        String nama = etNama.getText().toString().trim();
        String kendaraan = etKendaraan.getText().toString().trim();
        String nomorHP = etNomorHP.getText().toString().trim();

        // Validasi input
        if (nama.isEmpty() || kendaraan.isEmpty() || nomorHP.isEmpty() || rgStatus.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Ambil status
        int selectedStatusId = rgStatus.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedStatusId);
        String status = selectedRadioButton.getText().toString();

        if (isEditMode) {
            // UPDATE
            Driver driver = new Driver(driverId, nama, kendaraan, nomorHP, status);
            dbHelper.updateDriver(driver);
            Toast.makeText(this, "Data Driver berhasil diubah!", Toast.LENGTH_SHORT).show();
        } else {
            // CREATE
            Driver driver = new Driver(nama, kendaraan, nomorHP, status);
            dbHelper.addDriver(driver);
            Toast.makeText(this, "Driver baru berhasil ditambahkan!", Toast.LENGTH_SHORT).show();
        }

        finish(); // Kembali ke MainActivity
    }
}