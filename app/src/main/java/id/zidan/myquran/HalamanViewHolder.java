package id.zidan.myquran;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class HalamanViewHolder extends RecyclerView.ViewHolder {
    TextView tvInfoHalaman, tvAyatArab;
    ProgressBar progressBar;

    public HalamanViewHolder(@NonNull View itemView) {
        super(itemView);
        tvInfoHalaman = itemView.findViewById(R.id.tvInfoHalaman);
        tvAyatArab = itemView.findViewById(R.id.tvAyatArab);
        progressBar = itemView.findViewById(R.id.progressBar);

    }
}
