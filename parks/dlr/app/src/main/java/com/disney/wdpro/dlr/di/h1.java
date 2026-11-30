package com.disney.wdpro.dlr.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class h1 implements tk0.e<com.disney.wdpro.park.analytics.i> {
    private final tk0.j<Context> contextProvider;
    private final a1 module;

    private h1(a1 a1Var, tk0.j<Context> jVar) {
        this.module = a1Var;
        this.contextProvider = jVar;
    }

    public static h1 a(a1 a1Var, tk0.j<Context> jVar) {
        return new h1(a1Var, jVar);
    }

    public static com.disney.wdpro.park.analytics.i c(a1 a1Var, Context context) {
        return (com.disney.wdpro.park.analytics.i) tk0.i.e(a1Var.i(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.analytics.i get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
