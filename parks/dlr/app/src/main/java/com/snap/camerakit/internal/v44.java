package com.snap.camerakit.internal;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v44 implements hc {
    public final ConnectivityManager a;

    public v44(ConnectivityManager connectivityManager) {
        this.a = connectivityManager;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        my4 my4Var = my4.c;
        Network activeNetwork = this.a.getActiveNetwork();
        ny0 ny0Var = ny0.UNAVAILABLE;
        NetworkCapabilities networkCapabilities = activeNetwork != null ? this.a.getNetworkCapabilities(activeNetwork) : null;
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(1)) {
                ny0Var = ny0.WIFI;
            } else {
                ny0Var = networkCapabilities.hasTransport(0) ? ny0.WWAN : ny0.UNRECOGNIZED;
            }
        }
        return new my4(networkCapabilities != null ? networkCapabilities.hasCapability(12) : false, ny0Var);
    }
}
