package com.snap.camerakit.internal;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mt implements yd1 {
    public final wp2 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final e03 e;

    public mt(wp2 wp2Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, e03 e03Var) {
        this.a = wp2Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
        this.e = e03Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return i26.a((Context) this.a.get(), (ConnectivityManager) this.b.get(), (hc) this.c.get(), (nj1) this.d.get(), (yq5) this.e.get());
    }
}
