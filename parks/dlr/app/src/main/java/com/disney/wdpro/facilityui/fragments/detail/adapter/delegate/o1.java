package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class o1 implements tk0.e<n1> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private o1(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static o1 a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new o1(jVar, jVar2);
    }

    public static n1 c(Context context, com.disney.wdpro.commons.utils.l lVar) {
        return new n1(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n1 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
