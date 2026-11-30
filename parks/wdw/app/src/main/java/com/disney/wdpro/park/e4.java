package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class e4 implements jm0.e<com.disney.wdpro.commons.i18n.a> {
    private final jm0.j<Context> contextProvider;
    private final n1 module;

    private e4(n1 n1Var, jm0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static e4 a(n1 n1Var, jm0.j<Context> jVar) {
        return new e4(n1Var, jVar);
    }

    public static com.disney.wdpro.commons.i18n.a c(n1 n1Var, Context context) {
        return (com.disney.wdpro.commons.i18n.a) jm0.i.e(n1Var.P0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.i18n.a get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
