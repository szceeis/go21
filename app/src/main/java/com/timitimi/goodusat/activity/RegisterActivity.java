package com.timitimi.goodusat.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText; // WAJIB DIIMPORT
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.timitimi.goodusat.R;
import com.timitimi.goodusat.database.DataBaseHelper;

public class RegisterActivity extends AppCompatActivity {

    // 1. Deklarasi Variabel View
    private EditText editEmail;
    private EditText editPassword;
    private Button btnRegister;
    private TextView tvLinkLogin;

    private DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // 2. Inisialisasi View (View Binding Tradisional)
        editEmail = findViewById(R.id.et_register_email);
        editPassword = findViewById(R.id.et_register_password);
        btnRegister = findViewById(R.id.btn_register);
        tvLinkLogin = findViewById(R.id.tv_link_login);

        dbHelper = new DataBaseHelper(this); // Inisialisasi Database Helper

        // 3. Tambahkan Listener untuk Tombol Registrasi
        btnRegister.setOnClickListener(v -> attemptRegister());

        // Listener untuk pindah ke Login
        tvLinkLogin.setOnClickListener(v -> finish()); // Tutup RegisterActivity dan kembali ke Login
    }


    private void attemptRegister() {
        String email = editEmail.getText().toString().trim();
        String password = editPassword.getText().toString().trim();

        // Pengecekan kosong dan validasi dasar
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan Password tidak boleh kosong.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 6) {
            Toast.makeText(this, "Password minimal 6 karakter.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Logika Utama Registrasi
        if (dbHelper.registerUser(email, password)) {
            Toast.makeText(this, "Registrasi Berhasil! Silakan Login.", Toast.LENGTH_LONG).show();
            // Langsung tutup activity ini agar user diarahkan ke LoginActivity (yang ada di tumpukan Activity di belakang)
            finish();
        } else {
            Toast.makeText(this, "Registrasi Gagal. Email mungkin sudah terdaftar.", Toast.LENGTH_LONG).show();
        }
    }
}