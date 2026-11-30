package com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector;

import com.disney.wdpro.analytics.o;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<g> {
    private final j<nv.d> analyticsHelperProvider;
    private final j<tq.b<ir.a>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;

    private h(j<tq.b<ir.a>> jVar, j<o> jVar2, j<nv.d> jVar3) {
        this.contentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static h a(j<tq.b<ir.a>> jVar, j<o> jVar2, j<nv.d> jVar3) {
        return new h(jVar, jVar2, jVar3);
    }

    public static g c(tq.b<ir.a> bVar, o oVar, nv.d dVar) {
        return new g(bVar, oVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((tq.b) this.contentRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (nv.d) this.analyticsHelperProvider.get());
    }
}
