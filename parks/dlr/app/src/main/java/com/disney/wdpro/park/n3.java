package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class n3 implements tk0.e<gl.d> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final n1 module;

    private n3(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static n3 a(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new n3(n1Var, jVar, jVar2);
    }

    public static gl.d c(n1 n1Var, Context context, com.disney.wdpro.analytics.o oVar) {
        return (gl.d) tk0.i.e(n1Var.y0(context, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gl.d get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
