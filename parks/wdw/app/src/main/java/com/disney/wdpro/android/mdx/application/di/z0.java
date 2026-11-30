package com.disney.wdpro.android.mdx.application.di;

import com.google.gson.GsonBuilder;

/* JADX INFO: loaded from: classes32.dex */
public final class z0 implements jm0.e<com.disney.wdpro.httpclient.h.a> {
    private final jm0.j<GsonBuilder> builderProvider;
    private final m0 module;

    private z0(m0 m0Var, jm0.j<GsonBuilder> jVar) {
        this.module = m0Var;
        this.builderProvider = jVar;
    }

    public static z0 a(m0 m0Var, jm0.j<GsonBuilder> jVar) {
        return new z0(m0Var, jVar);
    }

    public static com.disney.wdpro.httpclient.h.a c(m0 m0Var, GsonBuilder gsonBuilder) {
        return (com.disney.wdpro.httpclient.h.a) jm0.i.e(m0Var.r(gsonBuilder));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.h.a get() {
        return c(this.module, (GsonBuilder) this.builderProvider.get());
    }
}
