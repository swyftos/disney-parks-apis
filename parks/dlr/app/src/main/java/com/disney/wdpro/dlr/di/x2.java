package com.disney.wdpro.dlr.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class x2 implements tk0.e<com.disney.wdpro.park.settings.d0> {
    private final tk0.j<Context> contextProvider;
    private final a1 module;

    private x2(a1 a1Var, tk0.j<Context> jVar) {
        this.module = a1Var;
        this.contextProvider = jVar;
    }

    public static x2 a(a1 a1Var, tk0.j<Context> jVar) {
        return new x2(a1Var, jVar);
    }

    public static com.disney.wdpro.park.settings.d0 c(a1 a1Var, Context context) {
        return (com.disney.wdpro.park.settings.d0) tk0.i.e(a1Var.Y(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.d0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
