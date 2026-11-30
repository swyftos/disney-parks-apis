package com.snap.camerakit.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class i26 {
    public static final fk1 a(Context context, ConnectivityManager connectivityManager, hc hcVar, nj1 nj1Var, yq5 yq5Var) {
        vc0.j(context, "context");
        vc0.j(connectivityManager, "connectivityManager");
        vc0.j(hcVar, "networkStatusProvider");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(yq5Var, "schedulersProvider");
        a5 a5Var = new a5(new l2("networkStatusObservable"), yq5Var.a);
        fk1 fk1VarB0 = bd4.T(new go3(connectivityManager, nj1Var)).R(a5Var.g).W(a5Var.g).w(bd4.l(0L, 300L, TimeUnit.SECONDS, a5Var.g).q0(new mi5(hcVar))).f0().r0().B0();
        nj1Var.a(fk1VarB0.i(oi4.d, oi4.e, oi4.c));
        return fk1VarB0;
    }
}
