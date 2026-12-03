package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class d extends FrameLayout {
    private final m a;

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new m(this, context, GoogleMapOptions.a0(context, attributeSet));
        setClickable(true);
    }

    public void e(f fVar) {
        C0819m.e("getMapAsync() must be called on the main thread");
        C0819m.m(fVar, "callback must not be null.");
        this.a.r(fVar);
    }

    public void f(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            this.a.c(bundle);
            if (this.a.b() == null) {
                E4.a.k(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void g() {
        this.a.d();
    }

    public void h() {
        this.a.e();
    }

    public void i() {
        this.a.f();
    }

    public void j() {
        this.a.g();
    }

    public void k(Bundle bundle) {
        this.a.h(bundle);
    }

    public void l() {
        this.a.i();
    }

    public void m() {
        this.a.j();
    }

    public d(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new m(this, context, GoogleMapOptions.a0(context, attributeSet));
        setClickable(true);
    }
}
