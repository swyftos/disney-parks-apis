package com.snap.camerakit.internal;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d40 implements yd1 {
    public final yd1 a;

    public d40(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.a.get();
        vc0.j(connectivityManager, "connectivityManager");
        return new v44(connectivityManager);
    }
}
