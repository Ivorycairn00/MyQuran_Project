package id.zidan.myquran;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

public class BacaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_baca);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        HalamanAdapter adapter = new HalamanAdapter(this);
        viewPager.setAdapter(adapter);

        int halamanAwal = getIntent().getIntExtra("halaman", 1);
        viewPager.setCurrentItem(halamanAwal - 1, false);

        int nomorJuz = getIntent().getIntExtra("nomorJuz", 1);

    }
}