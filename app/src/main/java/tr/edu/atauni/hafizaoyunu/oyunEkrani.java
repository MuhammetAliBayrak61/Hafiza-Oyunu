    package tr.edu.atauni.hafizaoyunu;

    import androidx.appcompat.app.AppCompatActivity;
    import androidx.gridlayout.widget.GridLayout;
    import android.util.DisplayMetrics;
    import android.content.Intent;
    import android.os.Bundle;
    import android.os.Handler;
    import android.view.View;
    import android.widget.TextView;
    import android.view.ViewGroup;
    import android.util.DisplayMetrics;

    import java.util.ArrayList;
    import java.util.Arrays;
    import java.util.Collections;
    import android.content.res.ColorStateList;
    import android.graphics.Color;
    import android.media.SoundPool;
    import android.media.AudioAttributes;
    import com.google.firebase.database.DatabaseReference;
    import com.google.firebase.database.FirebaseDatabase;
    public class oyunEkrani extends AppCompatActivity {
       int tema;
        int carpani = 1;
        SoundPool soundPool;
        int sesFlip, sesDogru, sesYanlis;
        GridLayout grdLyt;
        TextView karsilamaTv, hamleTv, sureTv;

        Kart ilkKart = null;
        Kart ikinciKart = null;

        boolean bekle = false;
        boolean oyunBitti = false;

        int hamleSayisi = 0;
        int eslesenKartSayisi = 0;

        int sure = 0;
        Handler sureHandler = new Handler();

        ArrayList<Kart> kartListesi = new ArrayList<>();

        int satir;
        int sutun;
        int toplamKart;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);


            setContentView(R.layout.activity_oyun_ekrani);AudioAttributes audioAttributes = new AudioAttributes.Builder()

                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build();


            soundPool = new SoundPool.Builder()
                    .setMaxStreams(3)
                    .setAudioAttributes(audioAttributes)
                    .build();

            sesFlip = soundPool.load(this, R.raw.flip, 1);
            sesDogru = soundPool.load(this, R.raw.dogru, 1);
            sesYanlis = soundPool.load(this, R.raw.yanlis, 1);
            int boyut = getIntent().getIntExtra("boyut", 4);
            tema = getIntent().getIntExtra("tema", 0);
            if (boyut == 4) {
                carpani = 1;
            } else if (boyut == 6) {
                carpani = 6;
            } else if (boyut == 8) {
                carpani = 12;
            }


            satir = boyut;
            sutun = boyut;
            toplamKart = satir * sutun;
            grdLyt = findViewById(R.id.grdLyt);

            grdLyt.setPadding(0, 0, 0, 0);
            grdLyt.setUseDefaultMargins(false);
            grdLyt.setAlignmentMode(GridLayout.ALIGN_MARGINS);

            karsilamaTv = findViewById(R.id.karsilamaTv);
            hamleTv = findViewById(R.id.hamleTv);
            sureTv = findViewById(R.id.sureTv);

            String isim = getIntent().getStringExtra("ism");
            karsilamaTv.setText(isim + " Başarılar!");

            grdLyt.setRowCount(satir);
            grdLyt.setColumnCount(sutun);

            if (savedInstanceState == null) {
                kartlariOlustur(); // ilk açılış
            } else {
                kartlariGeriYukle(savedInstanceState);
                durumuGeriYukle(savedInstanceState);
            }


            if (savedInstanceState != null) {
                durumuGeriYukle(savedInstanceState);
            }

            sureyiBaslat();
        }

        private void kartlariOlustur() {

            Kart[] kartlar = new Kart[toplamKart];

            for (int i = 0; i < toplamKart; i++) {

                int resId;

                if (tema == 0) {          // KART
                    resId = (i / 2) * 2;
                } else if (tema == 1) {   // SAYI
                    resId = 68 + (i / 2) * 2;
                } else {                  // HAYVAN
                    resId = 132 + (i / 2) * 2;
                }

                kartlar[i] = new Kart(this, resId, i + 100);
            }


            Collections.shuffle(Arrays.asList(kartlar));

            DisplayMetrics dm = getResources().getDisplayMetrics();

            int ekranGenislik = dm.widthPixels;
            int ekranYukseklik = dm.heightPixels;

            // 🔥 üstteki yazılar + alttaki buton için pay bırak
            int ustAlan = (int) (180 * dm.density);
            int altAlan = (int) (80 * dm.density);

            int kullanilabilirYukseklik = ekranYukseklik - altAlan;

            // 🔥 ASIL DOĞRU HESAP
            boolean yatay = getResources().getConfiguration().orientation
                    == android.content.res.Configuration.ORIENTATION_LANDSCAPE;

            int kartBoyut;

            if (yatay) {
                // YATAY: TAM GENİŞLİK, AŞAĞI TAŞABİLİR
                kartBoyut = (int) ((ekranGenislik / (float) sutun) * 0.35f);
            } else {
                int genislikBazli = ekranGenislik / sutun;
                int yukseklikBazli = kullanilabilirYukseklik/ satir;


                kartBoyut = (int) (Math.min(genislikBazli, yukseklikBazli) * 1f);
            }

            int toplamGridGenislik = kartBoyut * sutun;
            int bosluk = ekranGenislik - toplamGridGenislik;

            if (bosluk > 0) {
                grdLyt.setPadding(bosluk / 2, 0, bosluk / 2, 0);
            }
            grdLyt.getLayoutParams().width = ViewGroup.LayoutParams.MATCH_PARENT;
            grdLyt.getLayoutParams().height = ViewGroup.LayoutParams.WRAP_CONTENT;


            for (final Kart kart : kartlar) {

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = kartBoyut;
                params.height = kartBoyut;
                kart.setLayoutParams(params);

                kartListesi.add(kart);
                grdLyt.addView(kart);

                kart.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        kartTiklandi(kart);
                    }
                });
            }
        }









        private void kartTiklandi(Kart kart) {
            soundPool.play(sesFlip, 1, 1, 0, 0, 1);
            if (bekle || kart.acikMi || kart.eslesti) return;
            kart.getBackground().clearColorFilter();
            kart.dondur();

            if (ilkKart == null) {
                ilkKart = kart;
                return;
            }

            ikinciKart = kart;
            hamleSayisi++;
            hamleTv.setText("Hamle: " + hamleSayisi);

            if (ilkKart.resId == ikinciKart.resId) {
                soundPool.play(sesDogru, 1, 1, 0, 0, 1);
                ilkKart.eslesti = true;
                ikinciKart.eslesti = true;
                eslesenKartSayisi += 2;

                ilkKart = null;
                ikinciKart = null;

                if (eslesenKartSayisi == toplamKart) {
                    oyunBitti();
                }
            } else {
                soundPool.play(sesYanlis, 1, 1, 0, 0, 1);

                bekle = true;
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        ilkKart.getBackground().mutate().clearColorFilter();
                        ikinciKart.getBackground().mutate().clearColorFilter();


                        ilkKart.dondur();
                        ikinciKart.dondur();
                        ilkKart = null;
                        ikinciKart = null;
                        bekle = false;
                    }
                }, 1000);
            }
        }

        private void sureyiBaslat() {
            sureHandler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (!oyunBitti) {
                        sure++;
                        sureTv.setText("Süre: " + sure);
                        sureHandler.postDelayed(this, 1000);
                    }
                }
            }, 1000);
        }

        private void oyunBitti() {
            oyunBitti = true;
            sureHandler.removeCallbacksAndMessages(null);

            int temelSkor = 1000 - (hamleSayisi * 10) - (sure * 2);
            if (temelSkor < 0) temelSkor = 0;

            int skor = temelSkor * carpani;

            DatabaseReference ref = FirebaseDatabase.getInstance()
                    .getReference("skorlar");

            String isim = getIntent().getStringExtra("ism");
            Skor yeniSkor = new Skor(isim, skor, sure);

            ref.push().setValue(yeniSkor);


            Intent i = new Intent(this, Sonuc.class);
            i.putExtra("hamle", hamleSayisi);
            i.putExtra("sure", sure);
            i.putExtra("skor", skor);

            startActivity(i);
            finish();
        }


        @Override
        protected void onSaveInstanceState(Bundle outState) {
            super.onSaveInstanceState(outState);

            outState.putInt("hamle", hamleSayisi);
            outState.putInt("sure", sure);
            outState.putInt("eslesen", eslesenKartSayisi);
            int[] resIdler = new int[kartListesi.size()];

            for (int i = 0; i < kartListesi.size(); i++) {
                resIdler[i] = kartListesi.get(i).resId;
            }

            outState.putIntArray("residler", resIdler);

            boolean[] aciklar = new boolean[kartListesi.size()];
            boolean[] eslesenler = new boolean[kartListesi.size()];

            for (int i = 0; i < kartListesi.size(); i++) {
                aciklar[i] = kartListesi.get(i).acikMi;
                eslesenler[i] = kartListesi.get(i).eslesti;
            }

            outState.putBooleanArray("aciklar", aciklar);
            outState.putBooleanArray("eslesenler", eslesenler);
        }

        private void durumuGeriYukle(Bundle savedInstanceState) {
            hamleSayisi = savedInstanceState.getInt("hamle");
            sure = savedInstanceState.getInt("sure");
            eslesenKartSayisi = savedInstanceState.getInt("eslesen");

            hamleTv.setText("Hamle: " + hamleSayisi);
            sureTv.setText("Süre: " + sure);

            boolean[] aciklar = savedInstanceState.getBooleanArray("aciklar");
            boolean[] eslesenler = savedInstanceState.getBooleanArray("eslesenler");

            for (int i = 0; i < kartListesi.size(); i++) {
                Kart k = kartListesi.get(i);
                k.acikMi = aciklar[i];
                k.eslesti = eslesenler[i];

                if (k.acikMi || k.eslesti) {
                    k.setBackground(k.onPlan);
                } else {
                    k.setBackground(k.arkaPlan);
                }
            }
            bekle = false;
            ilkKart = null;
            ikinciKart = null;
            int acikKartSayisi = 0;
            Kart acikKart = null;

            for (Kart k : kartListesi) {
                if (k.acikMi && !k.eslesti) {
                    acikKartSayisi++;
                    acikKart = k;
                }
            }

    // Eğer sadece 1 kart açıksa → kapat
            if (acikKartSayisi == 1 && acikKart != null) {
                acikKart.acikMi = false;
                acikKart.setBackground(acikKart.arkaPlan);
            }

        }


        private void oyunuYenidenBaslat() {
            Intent intent = getIntent();
            finish();
            startActivity(intent);
        }
        private void kartlariGeriYukle(Bundle savedInstanceState) {

            int[] resIdler = savedInstanceState.getIntArray("residler");

            grdLyt.removeAllViews();
            kartListesi.clear();

            int ekranGenislik = getResources().getDisplayMetrics().widthPixels;
            int ekranYukseklik = getResources().getDisplayMetrics().heightPixels;

// üst alan: toolbar + textler
            int ustAlan = (int) (180 * getResources().getDisplayMetrics().density);

// alt alan: buton
            int altAlan = (int) (80 * getResources().getDisplayMetrics().density);

            int kullanilabilirYukseklik = ekranYukseklik - ustAlan - altAlan;

            boolean yatay = getResources().getConfiguration().orientation
                    == android.content.res.Configuration.ORIENTATION_LANDSCAPE;

            int kartBoyut;

            if (yatay) {
                // YATAY → ASLA DOKUNMUYORUZ
                kartBoyut = (int) ((ekranGenislik / (float) sutun) * 0.35f);
            } else {
                int genislikBazli = ekranGenislik / sutun;
                int yukseklikBazli = kullanilabilirYukseklik / satir;

// %85–90 arası EN GÜVENLİ ARALIK
                kartBoyut = (int) (Math.min(genislikBazli, yukseklikBazli) * 1f);
            }



// 🔥 YATAYDA ORTALAMA (SAĞ-SOL BOŞLUK SORUNU)
            int toplamGridGenislik = kartBoyut * sutun;
            int bosluk = ekranGenislik - toplamGridGenislik;

            if (bosluk > 0) {
                grdLyt.setPadding(bosluk / 2, 0, bosluk / 2, 0);
            }


            ViewGroup.LayoutParams gridParams = grdLyt.getLayoutParams();
            gridParams.width = ViewGroup.LayoutParams.MATCH_PARENT;

            grdLyt.setLayoutParams(gridParams);


            for (int i = 0; i < resIdler.length; i++) {

                Kart kart = new Kart(this, resIdler[i], i + 100);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = kartBoyut;
                params.height = kartBoyut;
                kart.setLayoutParams(params);

                kartListesi.add(kart);
                grdLyt.addView(kart);

                final Kart tiklananKart = kart;
                kart.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        kartTiklandi(tiklananKart);
                    }
                });
            }
        }


    }
