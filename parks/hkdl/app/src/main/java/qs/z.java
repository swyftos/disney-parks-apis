package qs;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.fragments.y0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z implements dl0.e<y> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<o> diningFacetStrategyProvider;
    private final dl0.j<y0> facilityConfigProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private z(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<o> jVar3, dl0.j<y0> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<bp.l> jVar6) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.diningFacetStrategyProvider = jVar3;
        this.facilityConfigProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.glueTextUtilProvider = jVar6;
    }

    public static z a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<o> jVar3, dl0.j<y0> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<bp.l> jVar6) {
        return new z(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static y c(Context context, com.disney.wdpro.commons.x xVar, o oVar, y0 y0Var, LiveConfigurations liveConfigurations, bp.l lVar) {
        return new y(context, xVar, oVar, y0Var, liveConfigurations, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (o) this.diningFacetStrategyProvider.get(), (y0) this.facilityConfigProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
