package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class d extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f29360a;

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29360a = new m(this, context, GoogleMapOptions.a0(context, attributeSet));
        setClickable(true);
    }

    public void e(f fVar) {
        C2608m.e("getMapAsync() must be called on the main thread");
        C2608m.m(fVar, "callback must not be null.");
        this.f29360a.r(fVar);
    }

    public void f(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            this.f29360a.c(bundle);
            if (this.f29360a.b() == null) {
                D4.a.k(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void g() {
        this.f29360a.d();
    }

    public void h() {
        this.f29360a.e();
    }

    public void i() {
        this.f29360a.f();
    }

    public void j() {
        this.f29360a.g();
    }

    public void k(Bundle bundle) {
        this.f29360a.h(bundle);
    }

    public void l() {
        this.f29360a.i();
    }

    public void m() {
        this.f29360a.j();
    }

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29360a = new m(this, context, GoogleMapOptions.a0(context, attributeSet));
        setClickable(true);
    }
}
