package com.disney.wdpro.facilityui.business;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<m> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<o> diningFacetStrategyProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private n(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<o> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.diningFacetStrategyProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static n a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<o> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        return new n(jVar, jVar2, jVar3, jVar4);
    }

    public static m c(Context context, com.disney.wdpro.commons.x xVar, o oVar, com.disney.wdpro.commons.utils.l lVar) {
        return new m(context, xVar, oVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (o) this.diningFacetStrategyProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
