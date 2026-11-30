package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class y implements tk0.e<x> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<ao.c> facilityUIAnalyticsTrackerProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private y(tk0.j<Context> jVar, tk0.j<ao.c> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.facilityUIAnalyticsTrackerProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static y a(tk0.j<Context> jVar, tk0.j<ao.c> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new y(jVar, jVar2, jVar3);
    }

    public static x c(Context context, ao.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        return new x(context, cVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.contextProvider.get(), (ao.c) this.facilityUIAnalyticsTrackerProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
