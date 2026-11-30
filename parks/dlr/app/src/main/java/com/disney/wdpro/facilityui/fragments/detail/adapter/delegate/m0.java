package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class m0 implements tk0.e<l0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private m0(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static m0 a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new m0(jVar, jVar2);
    }

    public static l0 c(Context context, com.disney.wdpro.commons.utils.l lVar) {
        return new l0(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
