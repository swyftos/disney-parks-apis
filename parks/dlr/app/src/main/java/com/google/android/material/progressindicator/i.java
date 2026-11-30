package com.google.android.material.progressindicator;

import android.animation.Animator;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
abstract class i<T extends Animator> {
    protected j a;
    protected final List<h.a> b = new ArrayList();

    protected i(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.b.add(new h.a());
        }
    }

    abstract void a();

    protected float b(int i, int i2, int i3) {
        return r4.a.b((i - i2) / i3, BitmapDescriptorFactory.HUE_RED, 1.0f);
    }

    public abstract void c();

    public abstract void d(androidx.vectordrawable.graphics.drawable.b bVar);

    protected void e(j jVar) {
        this.a = jVar;
    }

    abstract void f();

    abstract void g();

    public abstract void h();
}
