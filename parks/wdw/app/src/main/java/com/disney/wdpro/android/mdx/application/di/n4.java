package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class n4 implements jm0.e<com.disney.wdpro.facilityui.manager.k> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final k3 module;

    private n4(k3 k3Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.module = k3Var;
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static n4 a(k3 k3Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new n4(k3Var, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.k c(k3 k3Var, Context context, com.disney.wdpro.commons.utils.l lVar) {
        return (com.disney.wdpro.facilityui.manager.k) jm0.i.e(k3Var.G(context, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.k get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
