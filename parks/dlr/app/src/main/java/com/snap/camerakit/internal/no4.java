package com.snap.camerakit.internal;

import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class no4 {
    public static my4 a(Network network, hx hxVar) {
        ny0 ny0Var = ny0.UNAVAILABLE;
        NetworkCapabilities networkCapabilities = network != null ? (NetworkCapabilities) hxVar.a(network) : null;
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
