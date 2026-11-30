package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class w3 implements tk0.e<com.disney.wdpro.commons.settings.f> {
    private final tk0.j<Context> contextProvider;
    private final n1 module;

    private w3(n1 n1Var, tk0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static w3 a(n1 n1Var, tk0.j<Context> jVar) {
        return new w3(n1Var, jVar);
    }

    public static com.disney.wdpro.commons.settings.f c(n1 n1Var, Context context) {
        return (com.disney.wdpro.commons.settings.f) tk0.i.e(n1Var.H0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.f get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
