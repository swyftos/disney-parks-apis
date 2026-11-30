package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class v5 implements jm0.e<c5> {
    private final jm0.j<Context> contextProvider;
    private final f5 module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private v5(f5 f5Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2) {
        this.module = f5Var;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static v5 a(f5 f5Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2) {
        return new v5(f5Var, jVar, jVar2);
    }

    public static c5 c(f5 f5Var, Context context, com.disney.wdpro.commons.n nVar) {
        return (c5) jm0.i.e(f5Var.q(context, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c5 get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
