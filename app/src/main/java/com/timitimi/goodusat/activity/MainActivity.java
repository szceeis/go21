package com.timitimi.goodusat.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import com.timitimi.goodusat.R;
import com.timitimi.goodusat.adapter.DriverAdapter;
import com.timitimi.goodusat.database.DataBaseHelper;
import com.timitimi.goodusat.model.Driver;
import java.util.List;

public class MainActivity extends AppCompatActivity implements DriverAdapter.OnDriverChangeListener {

    private DataBaseHelper dbHelper;
    private RecyclerView recyclerView;
    private DriverAdapter adapter;
    private TextView tvEmpty; // Pastikan Anda punya ID tv_empty_view di XML

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Atur ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("GO21 - Daftar Driver");
        }

        dbHelper = new DataBaseHelper(this);

        // FIX: Mengganti ID yang salah (recycler_view_drivers) menjadi ID yang benar (rv_drivers)
        recyclerView = findViewById(R.id.rv_drivers);

        // Pastikan Anda menambahkan ID ini di XML jika belum ada
        tvEmpty = findViewById(R.id.tv_empty_view);

        FloatingActionButton fabAdd = findViewById(R.id.fab_add_driver);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // FIX: Menggunakan setOnClickListener yang benar dan ringkas (Lambda)
        fabAdd.setOnClickListener(v -> {
            // Pindah ke AddEditDriverActivity untuk menambah data baru
            startActivity(new Intent(MainActivity.this, AddEditDriverActivity.class));
        });

        loadDriverData();
    }

    // Dipanggil saat Activity kembali fokus (setelah Add/Edit/Delete)
    @Override
    protected void onResume() {
        super.onResume();
        loadDriverData();
    }

    // Memuat data driver dari database dan menampilkan di RecyclerView
    private void loadDriverData() {
        List<Driver> driverList = dbHelper.getAllDrivers();

        if (driverList.isEmpty()) {
            // Pastikan Anda punya ID tv_empty_view di XML
            if (tvEmpty != null) tvEmpty.setVisibility(View.VISIBLE);
            if (recyclerView != null) recyclerView.setVisibility(View.GONE);
        } else {
            if (tvEmpty != null) tvEmpty.setVisibility(View.GONE);
            if (recyclerView != null) recyclerView.setVisibility(View.VISIBLE);

            // Inisialisasi adapter hanya jika belum diinisialisasi atau data berubah
            if (adapter == null) {
                adapter = new DriverAdapter(this, driverList, this);
                recyclerView.setAdapter(adapter);
            } else {
                // Untuk update data yang lebih efisien tanpa inisialisasi ulang adapter
                adapter.updateData(driverList);
            }
        }
    }

    // Implementasi interface dari Adapter setelah delete
    @Override
    public void onDriverDeleted() {
        loadDriverData();
    }

    // --- MENU BAR (LOGOUT) ---

    // 1. Membuat Menu (Logout)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    // 2. Menangani Klik Menu (Logout)
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Cek ID item yang diklik (Anda harus mendefinisikan menu_logout di res/menu/menu_main.xml)
        if (item.getItemId() == R.id.menu_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // 3. Logika Logout
    private void logout() {
        // Hapus Status Login di SharedPreferences
        SharedPreferences prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE);
        prefs.edit().putBoolean("isLoggedIn", false).apply();

        Toast.makeText(this, "Anda telah Logout.", Toast.LENGTH_SHORT).show();

        // Pindah kembali ke LoginActivity
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish(); // Menutup MainActivity
    }
}