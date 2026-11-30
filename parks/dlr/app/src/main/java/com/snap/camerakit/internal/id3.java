package com.snap.camerakit.internal;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class id3 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ ik3 a;
    public final /* synthetic */ go3 b;

    public id3(ik3 ik3Var, go3 go3Var) {
        this.a = ik3Var;
        this.b = go3Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        vc0.j(network, "network");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z) {
        vc0.j(network, "network");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        vc0.j(network, "network");
        vc0.j(networkCapabilities, "networkCapabilities");
        ik3 ik3Var = this.a;
        my4 my4Var = my4.c;
        ik3Var.a(no4.a(network, new h33(this.b.a)));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        vc0.j(network, "network");
        vc0.j(linkProperties, "linkProperties");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLosing(Network network, int i) {
        vc0.j(network, "network");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        vc0.j(network, "network");
        this.a.a(my4.c);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        this.a.a(my4.c);
    }
}
