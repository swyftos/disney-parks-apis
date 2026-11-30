package com.snap.camerakit.internal;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cc6 implements yd1 {
    public final wp2 a;

    public cc6(wp2 wp2Var) {
        this.a = wp2Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Object systemService = ((Context) this.a.get()).getSystemService("connectivity");
        vc0.g(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager) systemService;
    }
}
