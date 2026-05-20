package tr.edu.atauni.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;
import android.content.Intent;
import android.view.View;
import android.content.SharedPreferences;

public class Sonuc extends AppCompatActivity {

    TextView enYuksekSkorTv;

    TextView sonucTv;
    TextView hamleTv;
    TextView sureTv;
    TextView skorTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sonuc);
        enYuksekSkorTv = findViewById(R.id.enYuksekSkorTv);



        sonucTv = findViewById(R.id.sonucTv);
        hamleTv  = findViewById(R.id.hamleTv);
        sureTv   = findViewById(R.id.sureTv);
        skorTv   = findViewById(R.id.skorTv);


        int hamle = getIntent().getIntExtra("hamle", 0);
        int sure  = getIntent().getIntExtra("sure", 0);


        sonucTv.setText("🎉 KAZANDIN!");
        hamleTv.setText("Hamle: " + hamle);
        sureTv.setText("Süre: " + sure + " sn");


        int skor = getIntent().getIntExtra("skor", 0);
        skorTv.setText("Skor: " + skor);

        enYuksekSkoruKaydet(skor);

        int enYuksek = enYuksekSkoruGetir();
        enYuksekSkorTv.setText("En Yüksek Skor: " + enYuksek);


    }
    public void yenidenBaslat(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }


    private void enYuksekSkoruKaydet(int skor) {
        SharedPreferences sp = getSharedPreferences("SKOR", MODE_PRIVATE);
        int enYuksek = sp.getInt("enYuksek", 0);

        if (skor > enYuksek) {
            sp.edit().putInt("enYuksek", skor).apply();
        }
    }
    private int enYuksekSkoruGetir() {
        SharedPreferences sp = getSharedPreferences("SKOR", MODE_PRIVATE);
        return sp.getInt("enYuksek", 0);
    }



}
