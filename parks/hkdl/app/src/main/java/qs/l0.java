package qs;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l0 implements dl0.e<k0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<o> diningFacetStrategyProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private l0(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<o> jVar3, dl0.j<bp.l> jVar4) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.diningFacetStrategyProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static l0 a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<o> jVar3, dl0.j<bp.l> jVar4) {
        return new l0(jVar, jVar2, jVar3, jVar4);
    }

    public static k0 c(Context context, com.disney.wdpro.commons.x xVar, o oVar, bp.l lVar) {
        return new k0(context, xVar, oVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (o) this.diningFacetStrategyProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
