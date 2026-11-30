package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class t implements dl0.e<s> {
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.p> featureHappeningRepositoryProvider;

    private t(dl0.j<Context> jVar, dl0.j<js.p> jVar2, dl0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        this.contextProvider = jVar;
        this.featureHappeningRepositoryProvider = jVar2;
        this.analyticsUtilProvider = jVar3;
    }

    public static t a(dl0.j<Context> jVar, dl0.j<js.p> jVar2, dl0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        return new t(jVar, jVar2, jVar3);
    }

    public static s c(Context context, js.p pVar, com.disney.wdpro.park.analytics.f fVar) {
        return new s(context, pVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((Context) this.contextProvider.get(), (js.p) this.featureHappeningRepositoryProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
