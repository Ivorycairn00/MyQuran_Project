package id.zidan.myquran;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class HalamanAdapter extends RecyclerView.Adapter<HalamanViewHolder> {
    private Context context;
    private RequestQueue requestQueue;

    public HalamanAdapter(Context context) {
        this.context = context;
        this.requestQueue = Volley.newRequestQueue(context.getApplicationContext());
    }
    @Override
    public HalamanViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.halaman_interface, parent, false);
        return new HalamanViewHolder(view);
    }
    @Override
    public void onBindViewHolder(HalamanViewHolder holder, int position) {
        int halaman = position + 1;
        holder.tvInfoHalaman.setText("Halaman " + halaman);
        holder.tvAyatArab.setText("");
        holder.progressBar.setVisibility(View.VISIBLE);

        String url = "https://api.alquran.cloud/v1/page/" + halaman + "/quran-uthmani";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    holder.progressBar.setVisibility(View.GONE);
                    try {
                        JSONArray ayahs = response.getJSONObject("data").getJSONArray("ayahs");
                        StringBuilder teks = new StringBuilder();
                        String namaSurah = "";
                        int nomorJuz = 0;

                        String bismillah = "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ";

                        for (int i = 0; i < ayahs.length(); i++) {
                            JSONObject ayat = ayahs.getJSONObject(i);
                            int nomorSurah = ayat.getJSONObject("surah").getInt("number");

                            int nomorAyat = ayat.getInt("numberInSurah");
                            String isiAyat = ayat.getString("text");

                            if (nomorSurah != 1 && nomorSurah != 9 && nomorAyat == 1 && isiAyat.startsWith(bismillah)){
                                teks.append("\n").append(bismillah).append("\n");
                                isiAyat = isiAyat.replace(bismillah, "").trim();
                            }
                            teks.append(isiAyat)
                                    .append(" (").append(nomorAyat).append(") ");

                            namaSurah = ayat.getJSONObject("surah").getString("englishName");
                            nomorJuz = ayat.getInt("juz");
                        }

                        holder.tvInfoHalaman.setText("Juz " + nomorJuz + " • " + "Halaman " + halaman + " • " + namaSurah);
                        holder.tvAyatArab.setText(teks.toString());

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    holder.progressBar.setVisibility(View.GONE);
                    holder.tvAyatArab.setText("Gagal memuat halaman. Cek koneksi internet.");
                }
        );

        requestQueue.add(request);
    }
    @Override
    public int getItemCount() {
        return 604;
    }


}
