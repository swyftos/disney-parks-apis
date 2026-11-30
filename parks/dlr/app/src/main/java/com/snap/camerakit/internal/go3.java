package com.snap.camerakit.internal;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class go3 implements qo2 {
    public final ConnectivityManager a;
    public final nj1 b;

    public go3(ConnectivityManager connectivityManager, nj1 nj1Var) {
        vc0.j(connectivityManager, "connectivityManager");
        vc0.j(nj1Var, "disposeOnClose");
        this.a = connectivityManager;
        this.b = nj1Var;
    }

    public static final void a(go3 go3Var, id3 id3Var) {
        vc0.j(go3Var, "this$0");
        vc0.j(id3Var, "$callback");
        go3Var.a.unregisterNetworkCallback(id3Var);
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(ik3 ik3Var) {
        vc0.j(ik3Var, "observer");
        final id3 id3Var = new id3(ik3Var, this);
        this.a.registerDefaultNetworkCallback(id3Var);
        j95 j95Var = new j95(new jz4() { // from class: com.snap.camerakit.internal.zn3
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                go3.a(this.a, id3Var);
            }
        });
        this.b.a(j95Var);
        ik3Var.c(j95Var);
    }
}
