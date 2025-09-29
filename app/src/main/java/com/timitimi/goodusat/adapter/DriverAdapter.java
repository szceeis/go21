package com.timitimi.goodusat.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.timitimi.goodusat.R;
import com.timitimi.goodusat.activity.AddEditDriverActivity;
import com.timitimi.goodusat.activity.AddTripActivity;
import com.timitimi.goodusat.database.DataBaseHelper;
import com.timitimi.goodusat.model.Driver;
import java.util.List;
import java.util.Locale;

public class DriverAdapter extends RecyclerView.Adapter<DriverAdapter.DriverViewHolder> {

    private List<Driver> driverList;
    private Context context;
    private DataBaseHelper dbHelper;
    private OnDriverChangeListener changeListener;

    // Interface untuk notifikasi perubahan data ke MainActivity
    public interface OnDriverChangeListener {
        void onDriverDeleted();
    }

    public DriverAdapter(Context context, List<Driver> driverList, OnDriverChangeListener listener) {
        this.context = context;
        this.driverList = driverList;
        this.dbHelper = new DataBaseHelper(context);
        this.changeListener = listener;
    }

    @NonNull
    @Override
    public DriverViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_driver, parent, false);
        return new DriverViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DriverViewHolder holder, int position) {
        Driver driver = driverList.get(position);

        holder.tvNama.setText(driver.getNama());
        holder.tvKendaraan.setText(String.format("Kendaraan: %s", driver.getKendaraan()));
        holder.tvNomorHP.setText(String.format("No. HP: %s", driver.getNomorHP()));
        holder.tvStatus.setText(driver.getStatus());

        // Mengatur warna status
        if ("Online".equals(driver.getStatus())) {
            holder.tvStatus.setTextColor(Color.parseColor("#4CAF50")); // Hijau
        } else {
            holder.tvStatus.setTextColor(Color.parseColor("#F44336")); // Merah
        }

        // Tampilkan Rating
        float avgRating = dbHelper.getAverageRating(driver.getId());
        String ratingText = avgRating > 0
                ? String.format(Locale.getDefault(), "Rating: %.1f ★", avgRating)
                : "Belum Ada Rating";
        holder.tvRating.setText(ratingText);

        // Fitur Baru: Klik pada CardView untuk Riwayat/Rating
        holder.cardView.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddTripActivity.class);
            intent.putExtra("driver_id", driver.getId());
            intent.putExtra("driver_nama", driver.getNama());
            context.startActivity(intent);
        });

        // Atur warna latar belakang CardView menjadi ungu tipis
        holder.cardView.setCardBackgroundColor(context.getResources().getColor(R.color.purple_200, context.getTheme()));

        // Tombol Edit
        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditDriverActivity.class);
            intent.putExtra("is_edit", true);
            intent.putExtra("driver_id", driver.getId());
            intent.putExtra("nama", driver.getNama());
            intent.putExtra("kendaraan", driver.getKendaraan());
            intent.putExtra("nomorHP", driver.getNomorHP());
            intent.putExtra("status", driver.getStatus());
            context.startActivity(intent);
        });

        // Tombol Delete
        holder.btnDelete.setOnClickListener(v -> {
            dbHelper.deleteDriver(driver);
            Toast.makeText(context, "Driver " + driver.getNama() + " dihapus!", Toast.LENGTH_SHORT).show();
            // Panggil callback untuk me-refresh MainActivity
            if (changeListener != null) {
                changeListener.onDriverDeleted();
            }
        });
    }

    @Override
    public int getItemCount() {
        return driverList.size();
    }

    // Method baru untuk mengupdate data RecyclerView secara efisien
    public void updateData(List<Driver> newDriverList) {
        this.driverList.clear(); // Hapus data lama
        this.driverList.addAll(newDriverList); // Tambahkan data baru
        notifyDataSetChanged(); // Beri tahu RecyclerView untuk refresh tampilan
    }

    // ViewHolder (INI ADALAH KELAS YANG BENAR)
    public static class DriverViewHolder extends RecyclerView.ViewHolder {
        public TextView tvNama, tvKendaraan, tvNomorHP, tvStatus, tvRating;
        public Button btnEdit, btnDelete;
        public CardView cardView;

        // KONSTRUKTOR YANG BENAR DAN LENGKAP
        public DriverViewHolder(View view) {
            super(view);
            tvNama = view.findViewById(R.id.tv_driver_nama);
            tvKendaraan = view.findViewById(R.id.tv_driver_kendaraan);
            tvNomorHP = view.findViewById(R.id.tv_driver_nomor_hp);
            tvStatus = view.findViewById(R.id.tv_driver_status);
            tvRating = view.findViewById(R.id.tv_driver_rating);

            btnEdit = view.findViewById(R.id.btn_edit);
            btnDelete = view.findViewById(R.id.btn_delete);
            cardView = view.findViewById(R.id.card_driver_item);
        }
    }
}