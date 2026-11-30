package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements jm0.e<x> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<qo.c> facilityUIAnalyticsTrackerProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private y(jm0.j<Context> jVar, jm0.j<qo.c> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.facilityUIAnalyticsTrackerProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static y a(jm0.j<Context> jVar, jm0.j<qo.c> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new y(jVar, jVar2, jVar3);
    }

    public static x c(Context context, qo.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        return new x(context, cVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.contextProvider.get(), (qo.c) this.facilityUIAnalyticsTrackerProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
