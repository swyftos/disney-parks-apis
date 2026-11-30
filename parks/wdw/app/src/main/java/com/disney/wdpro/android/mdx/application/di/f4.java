package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class f4 implements jm0.e<com.disney.wdpro.park.settings.e0> {
    private final jm0.j<Context> contextProvider;
    private final k3 module;

    private f4(k3 k3Var, jm0.j<Context> jVar) {
        this.module = k3Var;
        this.contextProvider = jVar;
    }

    public static f4 a(k3 k3Var, jm0.j<Context> jVar) {
        return new f4(k3Var, jVar);
    }

    public static com.disney.wdpro.park.settings.e0 c(k3 k3Var, Context context) {
        return (com.disney.wdpro.park.settings.e0) jm0.i.e(k3Var.y(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.e0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
