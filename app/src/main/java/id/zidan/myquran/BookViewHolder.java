package id.zidan.myquran;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class BookViewHolder extends RecyclerView.ViewHolder {
    TextView textJuz;

    public BookViewHolder(View itemView, BookAdapter.KlikListener listener) {
        super(itemView);
        textJuz = itemView.findViewById(R.id.textJuz);
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (listener != null) {
                    listener.klik(view, getAdapterPosition());
                }
            }
        });
    }
    public void bind(Book book) {
        textJuz.setText("Juz " + book.getNomorJuz());
    }
}
