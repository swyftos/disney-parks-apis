package com.disney.wdpro.park;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g4 implements tk0.e<LocationManager> {
    private final tk0.j<Context> contextProvider;
    private final n1 module;

    private g4(n1 n1Var, tk0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static g4 a(n1 n1Var, tk0.j<Context> jVar) {
        return new g4(n1Var, jVar);
    }

    public static LocationManager c(n1 n1Var, Context context) {
        return (LocationManager) tk0.i.e(n1Var.R0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
