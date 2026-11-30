package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class r0 implements tk0.e<q0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private r0(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.facilityConfigProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static r0 a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new r0(jVar, jVar2, jVar3);
    }

    public static q0 c(Context context, com.disney.wdpro.facilityui.fragments.y0 y0Var, com.disney.wdpro.commons.utils.l lVar) {
        return new q0(context, y0Var, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
