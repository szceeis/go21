package com.timitimi.goodusat.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.timitimi.goodusat.R;
import com.timitimi.goodusat.database.DataBaseHelper;
import com.timitimi.goodusat.model.Perjalanan;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddTripActivity extends AppCompatActivity {

    private int driverId;
    private DataBaseHelper dbHelper;
    private EditText etTujuan;
    private RatingBar ratingBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_trip);

        dbHelper = new DataBaseHelper(this);

        TextView tvDriverName = findViewById(R.id.tv_trip_driver_name);
        etTujuan = findViewById(R.id.et_trip_tujuan);
        ratingBar = findViewById(R.id.rating_bar);
        Button btnSubmit = findViewById(R.id.btn_submit_rating);

        driverId = getIntent().getIntExtra("driver_id", -1);
        String driverName = getIntent().getStringExtra("driver_nama");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Beri Rating GO21");
        }

        tvDriverName.setText("Anda Sedang Memberi Rating Driver: " + driverName);

        btnSubmit.setOnClickListener(v -> submitTripAndRating());
    }

    private void submitTripAndRating() {
        String tujuan = etTujuan.getText().toString().trim();
        float rating = ratingBar.getRating();

        if (tujuan.isEmpty() || rating < 1.0f) {
            Toast.makeText(this, "Tujuan harus diisi dan minimal rating 1 bintang!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Ambil tanggal hari ini untuk riwayat perjalanan
        String currentDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());

        // Buat objek Perjalanan
        Perjalanan perjalanan = new Perjalanan(driverId, currentDate, tujuan, rating);

        // Simpan ke database
        dbHelper.addPerjalanan(perjalanan);
        Toast.makeText(this, String.format("Rating %.1f dan Riwayat perjalanan disimpan!", rating), Toast.LENGTH_LONG).show();

        finish();
    }
}