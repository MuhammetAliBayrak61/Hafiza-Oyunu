package tr.edu.atauni.hafizaoyunu;

import android.content.Context;
import android.graphics.drawable.Drawable;

import androidx.appcompat.widget.AppCompatButton;

public class Kart extends AppCompatButton {

    Drawable arkaPlan, onPlan;
    boolean acikMi = false;
    boolean eslesti = false;
    int resId;

    public Kart(Context cnt, int resimId, int kartId) {

        super(cnt);

        setId(kartId);
        resId = resimId;
        setSoundEffectsEnabled(false);

        arkaPlan = cnt.getDrawable(R.drawable.kart_arkaplan);
        if (resimId == 0) {
            onPlan = cnt.getDrawable(R.drawable.kart1);
        } else if (resimId == 2) {
            onPlan = cnt.getDrawable(R.drawable.kart2);
        } else if (resimId == 4) {
            onPlan = cnt.getDrawable(R.drawable.kart3);
        } else if (resimId == 6) {
            onPlan = cnt.getDrawable(R.drawable.kart4);
        } else if (resimId == 8) {
            onPlan = cnt.getDrawable(R.drawable.kart5);
        } else if (resimId == 10) {
            onPlan = cnt.getDrawable(R.drawable.kart6);
        } else if (resimId == 12) {
            onPlan = cnt.getDrawable(R.drawable.kart7);
        } else if (resimId == 14) {
            onPlan = cnt.getDrawable(R.drawable.kart8);
        } else if (resimId == 16) {
            onPlan = cnt.getDrawable(R.drawable.kart9);
        } else if (resimId == 18) {
            onPlan = cnt.getDrawable(R.drawable.kart10);
        } else if (resimId == 20) {
            onPlan = cnt.getDrawable(R.drawable.kart11);
        } else if (resimId == 22) {
            onPlan = cnt.getDrawable(R.drawable.kart12);
        } else if (resimId == 24) {
            onPlan = cnt.getDrawable(R.drawable.kart13);
        } else if (resimId == 26) {
            onPlan = cnt.getDrawable(R.drawable.kart14);
        } else if (resimId == 28) {
            onPlan = cnt.getDrawable(R.drawable.kart15);
        } else if (resimId == 30) {
            onPlan = cnt.getDrawable(R.drawable.kart16);
        } else if (resimId == 32) {
            onPlan = cnt.getDrawable(R.drawable.kart17);
        } else if (resimId == 34) {
            onPlan = cnt.getDrawable(R.drawable.kart18);
        } else if (resimId == 36) {
            onPlan = cnt.getDrawable(R.drawable.kart19);
        } else if (resimId == 38) {
            onPlan = cnt.getDrawable(R.drawable.kart20);
        } else if (resimId == 40) {
            onPlan = cnt.getDrawable(R.drawable.kart21);
        } else if (resimId == 42) {
            onPlan = cnt.getDrawable(R.drawable.kart22);
        } else if (resimId == 44) {
            onPlan = cnt.getDrawable(R.drawable.kart23);
        } else if (resimId == 46) {
            onPlan = cnt.getDrawable(R.drawable.kart24);
        } else if (resimId == 48) {
            onPlan = cnt.getDrawable(R.drawable.kart25);
        } else if (resimId == 50) {
            onPlan = cnt.getDrawable(R.drawable.kart26);
        } else if (resimId == 52) {
            onPlan = cnt.getDrawable(R.drawable.kart27);
        } else if (resimId == 54) {
            onPlan = cnt.getDrawable(R.drawable.kart28);
        } else if (resimId == 56) {
            onPlan = cnt.getDrawable(R.drawable.kart29);
        } else if (resimId == 58) {
            onPlan = cnt.getDrawable(R.drawable.kart30);
        } else if (resimId == 60) {
            onPlan = cnt.getDrawable(R.drawable.kart31);
        } else if (resimId == 62) {
            onPlan = cnt.getDrawable(R.drawable.kart32);
        }else if (resimId == 64) {
            onPlan = cnt.getDrawable(R.drawable.kart33);
        } else if (resimId == 66) {
        onPlan = cnt.getDrawable(R.drawable.kart_arkaplan);
    } else if (resimId == 68) {
        onPlan = cnt.getDrawable(R.drawable.sayi1);
    } else if (resimId == 70) {
        onPlan = cnt.getDrawable(R.drawable.sayi2);
    } else if (resimId == 72) {
        onPlan = cnt.getDrawable(R.drawable.sayi3);
    } else if (resimId == 74) {
        onPlan = cnt.getDrawable(R.drawable.sayi4);
    } else if (resimId == 76) {
        onPlan = cnt.getDrawable(R.drawable.sayi5);
    } else if (resimId == 78) {
        onPlan = cnt.getDrawable(R.drawable.sayi6);
    } else if (resimId == 80) {
        onPlan = cnt.getDrawable(R.drawable.sayi7);
    } else if (resimId == 82) {
        onPlan = cnt.getDrawable(R.drawable.sayi8);
    } else if (resimId == 84) {
        onPlan = cnt.getDrawable(R.drawable.sayi9);
    } else if (resimId == 86) {
        onPlan = cnt.getDrawable(R.drawable.sayi10);
    } else if (resimId == 88) {
        onPlan = cnt.getDrawable(R.drawable.sayi11);
    } else if (resimId == 90) {
        onPlan = cnt.getDrawable(R.drawable.sayi12);
    } else if (resimId == 92) {
        onPlan = cnt.getDrawable(R.drawable.sayi13);
    } else if (resimId == 94) {
        onPlan = cnt.getDrawable(R.drawable.sayi14);
    } else if (resimId == 96) {
        onPlan = cnt.getDrawable(R.drawable.sayi15);
    } else if (resimId == 98) {
        onPlan = cnt.getDrawable(R.drawable.sayi16);
    } else if (resimId == 100) {
        onPlan = cnt.getDrawable(R.drawable.sayi17);
    } else if (resimId == 102) {
        onPlan = cnt.getDrawable(R.drawable.sayi18);
    } else if (resimId == 104) {
        onPlan = cnt.getDrawable(R.drawable.sayi19);
    } else if (resimId == 106) {
        onPlan = cnt.getDrawable(R.drawable.sayi20);
    } else if (resimId == 108) {
        onPlan = cnt.getDrawable(R.drawable.sayi21);
    } else if (resimId == 110) {
        onPlan = cnt.getDrawable(R.drawable.sayi22);
    } else if (resimId == 112) {
        onPlan = cnt.getDrawable(R.drawable.sayi23);
    } else if (resimId == 114) {
        onPlan = cnt.getDrawable(R.drawable.sayi24);
    } else if (resimId == 116) {
        onPlan = cnt.getDrawable(R.drawable.sayi25);
    } else if (resimId == 118) {
        onPlan = cnt.getDrawable(R.drawable.sayi26);
    } else if (resimId == 120) {
        onPlan = cnt.getDrawable(R.drawable.sayi27);
    } else if (resimId == 122) {
        onPlan = cnt.getDrawable(R.drawable.sayi28);
    } else if (resimId == 124) {
        onPlan = cnt.getDrawable(R.drawable.sayi29);
    } else if (resimId == 126) {
        onPlan = cnt.getDrawable(R.drawable.sayi30);
    } else if (resimId == 128) {
        onPlan = cnt.getDrawable(R.drawable.sayi31);
    } else if (resimId == 130) {
        onPlan = cnt.getDrawable(R.drawable.sayi32);
    } else if (resimId == 132) {
        onPlan = cnt.getDrawable(R.drawable.hayvan1);
    } else if (resimId == 134) {
        onPlan = cnt.getDrawable(R.drawable.hayvan2);
    } else if (resimId == 136) {
        onPlan = cnt.getDrawable(R.drawable.hayvan3);
    } else if (resimId == 138) {
        onPlan = cnt.getDrawable(R.drawable.hayvan4);
    } else if (resimId == 140) {
        onPlan = cnt.getDrawable(R.drawable.hayvan5);
    } else if (resimId == 142) {
        onPlan = cnt.getDrawable(R.drawable.hayvan6);
    } else if (resimId == 144) {
        onPlan = cnt.getDrawable(R.drawable.hayvan7);
    } else if (resimId == 146) {
        onPlan = cnt.getDrawable(R.drawable.hayvan8);
    } else if (resimId == 148) {
        onPlan = cnt.getDrawable(R.drawable.hayvan9);
    } else if (resimId == 150) {
        onPlan = cnt.getDrawable(R.drawable.hayvan10);
    } else if (resimId == 152) {
        onPlan = cnt.getDrawable(R.drawable.hayvan11);
    } else if (resimId == 154) {
        onPlan = cnt.getDrawable(R.drawable.hayvan12);
    } else if (resimId == 156) {
        onPlan = cnt.getDrawable(R.drawable.hayvan13);
    } else if (resimId == 158) {
        onPlan = cnt.getDrawable(R.drawable.hayvan14);
    } else if (resimId == 160) {
        onPlan = cnt.getDrawable(R.drawable.hayvan15);
    } else if (resimId == 162) {
        onPlan = cnt.getDrawable(R.drawable.hayvan16);
    } else if (resimId == 164) {
        onPlan = cnt.getDrawable(R.drawable.hayvan17);
    } else if (resimId == 166) {
        onPlan = cnt.getDrawable(R.drawable.hayvan18);
    } else if (resimId == 168) {
        onPlan = cnt.getDrawable(R.drawable.hayvan19);
    } else if (resimId == 170) {
        onPlan = cnt.getDrawable(R.drawable.hayvan20);
    } else if (resimId == 172) {
        onPlan = cnt.getDrawable(R.drawable.hayvan21);
    } else if (resimId == 174) {
        onPlan = cnt.getDrawable(R.drawable.hayvan22);
    } else if (resimId == 176) {
        onPlan = cnt.getDrawable(R.drawable.hayvan23);
    } else if (resimId == 178) {
        onPlan = cnt.getDrawable(R.drawable.hayvan24);
    } else if (resimId == 180) {
        onPlan = cnt.getDrawable(R.drawable.hayvan25);
    } else if (resimId == 182) {
        onPlan = cnt.getDrawable(R.drawable.hayvan26);
    } else if (resimId == 184) {
        onPlan = cnt.getDrawable(R.drawable.hayvan27);
    } else if (resimId == 186) {
        onPlan = cnt.getDrawable(R.drawable.hayvan28);
    } else if (resimId == 188) {
        onPlan = cnt.getDrawable(R.drawable.hayvan29);
    } else if (resimId == 190) {
        onPlan = cnt.getDrawable(R.drawable.hayvan30);
    } else if (resimId == 192) {
        onPlan = cnt.getDrawable(R.drawable.hayvan31);
    } else if (resimId == 194) {
        onPlan = cnt.getDrawable(R.drawable.hayvan32);
    }







        setBackground(arkaPlan);
    }

    public void dondur() {

        animate()
                .rotationY(90)
                .setDuration(150)
                .withEndAction(new Runnable() {
                    @Override
                    public void run() {

                        if (acikMi) {
                            setBackground(arkaPlan);
                            acikMi = false;
                        } else {
                            setBackground(onPlan);
                            acikMi = true;
                        }

                        setRotationY(-90);
                        animate().rotationY(0).setDuration(150);
                    }
                });
    }

}
