package com.disney.wdpro.facilityui.business;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class n implements tk0.e<m> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<o> diningFacetStrategyProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private n(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<o> jVar3, tk0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.diningFacetStrategyProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static n a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<o> jVar3, tk0.j<com.disney.wdpro.commons.utils.l> jVar4) {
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
