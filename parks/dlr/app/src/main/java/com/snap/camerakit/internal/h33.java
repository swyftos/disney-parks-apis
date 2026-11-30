package com.snap.camerakit.internal;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class h33 extends an implements hx {
    public h33(Object obj) {
        super(1, obj, ConnectivityManager.class, "getNetworkCapabilities", "getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;", 0);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        return ((ConnectivityManager) this.b).getNetworkCapabilities((Network) obj);
    }
}
