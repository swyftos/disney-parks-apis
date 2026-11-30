package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.g1;
import androidx.core.view.l1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
class d extends g1.b {
    private final View c;
    private int d;
    private int e;
    private final int[] f;

    public d(View view) {
        super(0);
        this.f = new int[2];
        this.c = view;
    }

    public void c(g1 g1Var) {
        this.c.setTranslationY(BitmapDescriptorFactory.HUE_RED);
    }

    public void d(g1 g1Var) {
        this.c.getLocationOnScreen(this.f);
        this.d = this.f[1];
    }

    public l1 e(l1 l1Var, List<g1> list) {
        for (g1 g1Var : list) {
            if ((g1Var.d() & l1.r.d()) != 0) {
                this.c.setTranslationY(j90.a.c(this.e, 0, g1Var.c()));
                break;
            }
        }
        return l1Var;
    }

    public g1.a f(g1 g1Var, g1.a aVar) {
        this.c.getLocationOnScreen(this.f);
        int i = this.d - this.f[1];
        this.e = i;
        this.c.setTranslationY(i);
        return aVar;
    }
}
