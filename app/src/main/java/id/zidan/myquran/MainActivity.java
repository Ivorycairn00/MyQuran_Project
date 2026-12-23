package id.zidan.myquran;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private BookAdapter adapter;
    private List<Book> listJuz;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.rvJuz);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        int[] halamanAwal = {
                1, 22, 42, 62, 82, 102, 121, 142, 162, 182,
                201, 222, 242, 262, 282, 302, 322, 342, 362, 382,
                402, 422, 442, 462, 482, 502, 522, 542, 562, 582
        };

        List<Book> listJuz = new ArrayList<>();
        for (int i = 0; i < halamanAwal.length; i++) {
            listJuz.add(new Book(i + 1, halamanAwal[i]));
        }
        adapter = new BookAdapter(this, listJuz);
        recyclerView.setAdapter(adapter);

        adapter.setKlikListener(new BookAdapter.KlikListener() {
            @Override
            public void klik(View view, int position) {
                Book juzTerpilih = listJuz.get(position);
                Intent intent = new Intent(MainActivity.this, BacaActivity.class);
                intent.putExtra("halaman", juzTerpilih.getHalaman());
                intent.putExtra("nomorJuz", juzTerpilih.getNomorJuz());
                startActivity(intent);
            }
        });


    }
}