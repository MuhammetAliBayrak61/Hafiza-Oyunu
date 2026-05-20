package tr.edu.atauni.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {


    int seciliTema = 0;


    EditText isimText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Android 13 (API 33) ve üzeri için bildirim izni kontrolü
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS) !=
                    PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
        setContentView(R.layout.activity_main);

        isimText = findViewById(R.id.isimText);
    }

    public void kolay(View v) {
        oyunaGit(4);
    }

    public void orta(View v) {
        oyunaGit(6);
    }

    public void zor(View v) {
        oyunaGit(8);
    }

    private void oyunaGit(int boyut) {
        String isim = isimText.getText().toString().trim();

        if (isim.isEmpty()) {
            Toast.makeText(this, "Lütfen isim giriniz", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent i = new Intent(this, oyunEkrani.class);
        i.putExtra("ism", isim);
        i.putExtra("boyut", boyut);
        i.putExtra("tema", seciliTema);; // 👈 BURASI EKLENDİ
        startActivity(i);
    }
    public void temaKart(View v) {
        seciliTema = 0;
        Toast.makeText(this, "Kart teması seçildi", Toast.LENGTH_SHORT).show();
    }

    public void temaSayi(View v) {
        seciliTema = 1;
        Toast.makeText(this, "Sayı teması seçildi", Toast.LENGTH_SHORT).show();
    }

    public void temaHayvan(View v) {
        seciliTema = 2;
        Toast.makeText(this, "Hayvan teması seçildi", Toast.LENGTH_SHORT).show();
    }

}
