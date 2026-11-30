package com.disney.wdpro.android.mdx.application.di;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* JADX INFO: loaded from: classes32.dex */
public final class a1 implements jm0.e<Gson> {
    private final jm0.j<GsonBuilder> builderProvider;
    private final m0 module;

    private a1(m0 m0Var, jm0.j<GsonBuilder> jVar) {
        this.module = m0Var;
        this.builderProvider = jVar;
    }

    public static a1 a(m0 m0Var, jm0.j<GsonBuilder> jVar) {
        return new a1(m0Var, jVar);
    }

    public static Gson c(m0 m0Var, GsonBuilder gsonBuilder) {
        return (Gson) jm0.i.e(m0Var.p(gsonBuilder));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Gson get() {
        return c(this.module, (GsonBuilder) this.builderProvider.get());
    }
}
