package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class wb implements jm0.e<com.disney.wdpro.support.recyclerview.f> {
    private final jm0.j<Context> contextProvider;
    private final gb module;

    private wb(gb gbVar, jm0.j<Context> jVar) {
        this.module = gbVar;
        this.contextProvider = jVar;
    }

    public static wb a(gb gbVar, jm0.j<Context> jVar) {
        return new wb(gbVar, jVar);
    }

    public static com.disney.wdpro.support.recyclerview.f c(gb gbVar, Context context) {
        return (com.disney.wdpro.support.recyclerview.f) jm0.i.e(gbVar.L(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.recyclerview.f get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
