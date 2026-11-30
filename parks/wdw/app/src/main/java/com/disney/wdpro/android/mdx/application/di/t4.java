package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class t4 implements jm0.e<oo.c0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.j> couchBaseEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashhelperProvider;
    private final k3 module;

    private t4(k3 k3Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.dash.couchbase.j> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.module = k3Var;
        this.contextProvider = jVar;
        this.couchBaseEnvironmentProvider = jVar2;
        this.crashhelperProvider = jVar3;
    }

    public static t4 a(k3 k3Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.dash.couchbase.j> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new t4(k3Var, jVar, jVar2, jVar3);
    }

    public static oo.c0 c(k3 k3Var, Context context, com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.analytics.o oVar) {
        return (oo.c0) jm0.i.e(k3Var.M(context, jVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.c0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.dash.couchbase.j) this.couchBaseEnvironmentProvider.get(), (com.disney.wdpro.analytics.o) this.crashhelperProvider.get());
    }
}
