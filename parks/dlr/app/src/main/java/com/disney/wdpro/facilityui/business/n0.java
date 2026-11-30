package com.disney.wdpro.facilityui.business;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class n0 implements tk0.e<m0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private n0(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static n0 a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new n0(jVar, jVar2);
    }

    public static m0 c(Context context, com.disney.wdpro.commons.utils.l lVar) {
        return new m0(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
