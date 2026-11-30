package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<h> {
    private final jm0.j<qo.c> analyticsTrackerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private i(jm0.j<Context> jVar, jm0.j<qo.c> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.analyticsTrackerProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static i a(jm0.j<Context> jVar, jm0.j<qo.c> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new i(jVar, jVar2, jVar3);
    }

    public static h c(Context context, qo.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        return new h(context, cVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((Context) this.contextProvider.get(), (qo.c) this.analyticsTrackerProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
