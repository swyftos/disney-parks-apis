package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class v implements tk0.e<u> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.o> featureHappeningRepositoryProvider;

    private v(tk0.j<Context> jVar, tk0.j<yn.o> jVar2, tk0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        this.contextProvider = jVar;
        this.featureHappeningRepositoryProvider = jVar2;
        this.analyticsUtilProvider = jVar3;
    }

    public static v a(tk0.j<Context> jVar, tk0.j<yn.o> jVar2, tk0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        return new v(jVar, jVar2, jVar3);
    }

    public static u c(Context context, yn.o oVar, com.disney.wdpro.park.analytics.f fVar) {
        return new u(context, oVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((Context) this.contextProvider.get(), (yn.o) this.featureHappeningRepositoryProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
