package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.f1;
import androidx.core.view.k1;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
class c extends f1.b {
    private final View c;
    private int d;
    private int e;
    private final int[] f;

    public c(View view) {
        super(0);
        this.f = new int[2];
        this.c = view;
    }

    public void c(f1 f1Var) {
        this.c.setTranslationY(0.0f);
    }

    public void d(f1 f1Var) {
        this.c.getLocationOnScreen(this.f);
        this.d = this.f[1];
    }

    public k1 e(k1 k1Var, List<f1> list) {
        for (f1 f1Var : list) {
            if ((f1Var.d() & k1.r.d()) != 0) {
                this.c.setTranslationY(aa0.a.c(this.e, 0, f1Var.c()));
                break;
            }
        }
        return k1Var;
    }

    public f1.a f(f1 f1Var, f1.a aVar) {
        this.c.getLocationOnScreen(this.f);
        int i = this.d - this.f[1];
        this.e = i;
        this.c.setTranslationY(i);
        return aVar;
    }
}
