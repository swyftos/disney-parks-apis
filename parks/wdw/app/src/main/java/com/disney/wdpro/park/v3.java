package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class v3 implements jm0.e<com.disney.wdpro.commons.settings.f> {
    private final jm0.j<Context> contextProvider;
    private final n1 module;

    private v3(n1 n1Var, jm0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static v3 a(n1 n1Var, jm0.j<Context> jVar) {
        return new v3(n1Var, jVar);
    }

    public static com.disney.wdpro.commons.settings.f c(n1 n1Var, Context context) {
        return (com.disney.wdpro.commons.settings.f) jm0.i.e(n1Var.G0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.f get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
