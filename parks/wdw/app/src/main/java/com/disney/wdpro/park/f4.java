package com.disney.wdpro.park;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class f4 implements jm0.e<LocationManager> {
    private final jm0.j<Context> contextProvider;
    private final n1 module;

    private f4(n1 n1Var, jm0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static f4 a(n1 n1Var, jm0.j<Context> jVar) {
        return new f4(n1Var, jVar);
    }

    public static LocationManager c(n1 n1Var, Context context) {
        return (LocationManager) jm0.i.e(n1Var.Q0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
