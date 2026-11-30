package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class m3 implements jm0.e<hl.d> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final n1 module;

    private m3(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static m3 a(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new m3(n1Var, jVar, jVar2);
    }

    public static hl.d c(n1 n1Var, Context context, com.disney.wdpro.analytics.o oVar) {
        return (hl.d) jm0.i.e(n1Var.x0(context, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hl.d get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
