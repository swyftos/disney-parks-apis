package com.disney.wdpro.dlr.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g3 implements tk0.e<com.disney.wdpro.facilityui.manager.i> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final a1 module;

    private g3(a1 a1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.module = a1Var;
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static g3 a(a1 a1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new g3(a1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.i c(a1 a1Var, Context context, com.disney.wdpro.commons.utils.l lVar) {
        return (com.disney.wdpro.facilityui.manager.i) tk0.i.e(a1Var.h0(context, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.i get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
