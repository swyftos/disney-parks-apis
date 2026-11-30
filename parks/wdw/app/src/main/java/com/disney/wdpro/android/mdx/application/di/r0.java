package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class r0 implements jm0.e<com.disney.wdpro.park.analytics.i> {
    private final jm0.j<Context> contextProvider;
    private final m0 module;

    private r0(m0 m0Var, jm0.j<Context> jVar) {
        this.module = m0Var;
        this.contextProvider = jVar;
    }

    public static r0 a(m0 m0Var, jm0.j<Context> jVar) {
        return new r0(m0Var, jVar);
    }

    public static com.disney.wdpro.park.analytics.i c(m0 m0Var, Context context) {
        return (com.disney.wdpro.park.analytics.i) jm0.i.e(m0Var.i(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.analytics.i get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
