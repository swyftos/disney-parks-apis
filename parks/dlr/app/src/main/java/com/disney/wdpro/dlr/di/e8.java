package com.disney.wdpro.dlr.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e8 implements tk0.e<com.disney.wdpro.support.recyclerview.f> {
    private final tk0.j<Context> contextProvider;
    private final m7 module;

    private e8(m7 m7Var, tk0.j<Context> jVar) {
        this.module = m7Var;
        this.contextProvider = jVar;
    }

    public static e8 a(m7 m7Var, tk0.j<Context> jVar) {
        return new e8(m7Var, jVar);
    }

    public static com.disney.wdpro.support.recyclerview.f c(m7 m7Var, Context context) {
        return (com.disney.wdpro.support.recyclerview.f) tk0.i.e(m7Var.O(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.recyclerview.f get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
