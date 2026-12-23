package id.zidan.myquran;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookViewHolder> {
    private List<Book> listJuz;
    private Context context;

    private KlikListener listener;

    public BookAdapter(Context context, List<Book> listJuz) {
        this.context = context;
        this.listJuz = listJuz != null ? listJuz : new ArrayList<>();
    }

    public interface KlikListener {
        public void klik(View view, int position);
    }
    public void setKlikListener(KlikListener listener) {
        this.listener = listener;
    }

    @Override
    public BookViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.juz_card, parent, false);
        return new BookViewHolder(view, listener);
    }
    @Override
    public void onBindViewHolder(BookViewHolder holder, int position) {
        holder.bind(listJuz.get(position));
    }
    @Override
    public int getItemCount() {
        return listJuz.size();
    }
}
