package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class t implements jm0.e<s> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.p> featureHappeningRepositoryProvider;

    private t(jm0.j<Context> jVar, jm0.j<oo.p> jVar2, jm0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        this.contextProvider = jVar;
        this.featureHappeningRepositoryProvider = jVar2;
        this.analyticsUtilProvider = jVar3;
    }

    public static t a(jm0.j<Context> jVar, jm0.j<oo.p> jVar2, jm0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        return new t(jVar, jVar2, jVar3);
    }

    public static s c(Context context, oo.p pVar, com.disney.wdpro.park.analytics.f fVar) {
        return new s(context, pVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((Context) this.contextProvider.get(), (oo.p) this.featureHappeningRepositoryProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
