package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class i implements tk0.e<h> {
    private final tk0.j<ao.c> analyticsTrackerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private i(tk0.j<Context> jVar, tk0.j<ao.c> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.analyticsTrackerProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static i a(tk0.j<Context> jVar, tk0.j<ao.c> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new i(jVar, jVar2, jVar3);
    }

    public static h c(Context context, ao.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        return new h(context, cVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((Context) this.contextProvider.get(), (ao.c) this.analyticsTrackerProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
