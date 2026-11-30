package at;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c1 implements dl0.e<b1> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qs.v> facilityStatusRuleProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private c1(dl0.j<qs.v> jVar, dl0.j<Context> jVar2, dl0.j<LiveConfigurations> jVar3, dl0.j<bp.l> jVar4, dl0.j<qm.j> jVar5) {
        this.facilityStatusRuleProvider = jVar;
        this.contextProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static c1 a(dl0.j<qs.v> jVar, dl0.j<Context> jVar2, dl0.j<LiveConfigurations> jVar3, dl0.j<bp.l> jVar4, dl0.j<qm.j> jVar5) {
        return new c1(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static b1 c(qs.v vVar, Context context, LiveConfigurations liveConfigurations, bp.l lVar, qm.j jVar) {
        return new b1(vVar, context, liveConfigurations, lVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b1 get() {
        return c((qs.v) this.facilityStatusRuleProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (bp.l) this.glueTextUtilProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
