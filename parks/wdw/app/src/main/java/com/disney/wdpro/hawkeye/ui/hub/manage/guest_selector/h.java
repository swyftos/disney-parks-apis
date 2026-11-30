package com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector;

import com.disney.wdpro.analytics.o;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<g> {
    private final j<aw.d> analyticsHelperProvider;
    private final j<hr.b<wr.a>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;

    private h(j<hr.b<wr.a>> jVar, j<o> jVar2, j<aw.d> jVar3) {
        this.contentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static h a(j<hr.b<wr.a>> jVar, j<o> jVar2, j<aw.d> jVar3) {
        return new h(jVar, jVar2, jVar3);
    }

    public static g c(hr.b<wr.a> bVar, o oVar, aw.d dVar) {
        return new g(bVar, oVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((hr.b) this.contentRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (aw.d) this.analyticsHelperProvider.get());
    }
}
