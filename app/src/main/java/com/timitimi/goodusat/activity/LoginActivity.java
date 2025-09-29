package com.timitimi.goodusat.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText; // WAJIB DIIMPORT
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.timitimi.goodusat.R;
import com.timitimi.goodusat.database.DataBaseHelper;

public class LoginActivity extends AppCompatActivity {

    // 1. Deklarasi Variabel View
    private EditText editEmail;
    private EditText editPassword;
    private Button btnLogin;
    private TextView tvLinkRegister;

    private DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Pengecekan status login (Opsional, tapi disarankan)
        checkLoginStatus();

        // 2. Inisialisasi View (View Binding Tradisional)
        editEmail = findViewById(R.id.et_login_email);
        editPassword = findViewById(R.id.et_login_password);
        btnLogin = findViewById(R.id.btn_login);
        tvLinkRegister = findViewById(R.id.tv_link_register);

        dbHelper = new DataBaseHelper(this); // Inisialisasi Database Helper

        // 3. Tambahkan Listener untuk Tombol Login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptLogin();
            }
        });

        // Listener untuk pindah ke Registrasi
        tvLinkRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }

    private void checkLoginStatus() {
        SharedPreferences prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE);
        boolean isLoggedIn = prefs.getBoolean("isLoggedIn", false);
        if (isLoggedIn) {
            // Langsung pindah jika sudah login
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        }
    }

    private void attemptLogin() {
        String email = editEmail.getText().toString().trim();
        String password = editPassword.getText().toString().trim();

        // Pengecekan kosong
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan Password tidak boleh kosong.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Logika Utama Login
        if (dbHelper.checkUser(email, password)) {
            // Login Sukses. Simpan status di SharedPreferences.
            SharedPreferences prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE);
            prefs.edit().putBoolean("isLoggedIn", true).apply();

            Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show();

            // Pindah ke MainActivity
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Email atau Password salah.", Toast.LENGTH_SHORT).show();
        }
    }
}