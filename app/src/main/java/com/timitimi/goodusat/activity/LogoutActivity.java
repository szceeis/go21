package com.timitimi.goodusat.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LogoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Tidak perlu setContentView jika tidak ada tampilan.

        // Langsung jalankan logika logout saat Activity dibuat
        logout();
    }

    private void logout() {
        // Hapus status login di SharedPreferences
        SharedPreferences prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE);
        prefs.edit().putBoolean("isLoggedIn", false).apply();

        Toast.makeText(this, "Anda telah Logout.", Toast.LENGTH_SHORT).show();

        // Pindah kembali ke LoginActivity
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish(); // Menutup LogoutActivity
    }
}