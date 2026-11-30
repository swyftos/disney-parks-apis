package qs;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements dl0.e<m> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<o> diningFacetStrategyProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private n(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<o> jVar3, dl0.j<bp.l> jVar4) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.diningFacetStrategyProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static n a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<o> jVar3, dl0.j<bp.l> jVar4) {
        return new n(jVar, jVar2, jVar3, jVar4);
    }

    public static m c(Context context, com.disney.wdpro.commons.x xVar, o oVar, bp.l lVar) {
        return new m(context, xVar, oVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (o) this.diningFacetStrategyProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
