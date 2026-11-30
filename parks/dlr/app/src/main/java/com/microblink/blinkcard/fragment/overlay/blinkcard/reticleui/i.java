package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.widget.Button;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class i extends ViewPager.m {
    final /* synthetic */ Button a;
    final /* synthetic */ Button b;
    final /* synthetic */ Button c;
    final /* synthetic */ Button d;
    final /* synthetic */ df0.b e;
    final /* synthetic */ j f;

    i(j jVar, Button button, Button button2, Button button3, Button button4, df0.b bVar) {
        this.f = jVar;
        this.a = button;
        this.b = button2;
        this.c = button3;
        this.d = button4;
        this.e = bVar;
    }

    public void onPageSelected(int i) {
        if (i == 0) {
            this.a.setVisibility(0);
            this.b.setVisibility(0);
            this.c.setVisibility(8);
            this.d.setVisibility(8);
        } else if (i == this.e.getCount() - 1) {
            this.a.setVisibility(8);
            this.b.setVisibility(8);
            this.c.setVisibility(0);
            this.d.setVisibility(0);
        } else {
            this.a.setVisibility(8);
            this.b.setVisibility(0);
            this.d.setVisibility(8);
            this.c.setVisibility(0);
        }
        this.f.h.setActivePage(i);
        this.f.h.invalidate();
    }
}
