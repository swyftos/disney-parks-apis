package ls;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p0 implements dl0.e<ns.a> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final dl0.j<qs.u> facilityLocationRuleProvider;
    private final dl0.j<qs.v> facilityStatusRuleProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final d module;

    private p0(d dVar, dl0.j<Context> jVar, dl0.j<qs.u> jVar2, dl0.j<qs.v> jVar3, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<bp.l> jVar6) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.facilityLocationRuleProvider = jVar2;
        this.facilityStatusRuleProvider = jVar3;
        this.facilityConfigProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.glueTextUtilProvider = jVar6;
    }

    public static p0 a(d dVar, dl0.j<Context> jVar, dl0.j<qs.u> jVar2, dl0.j<qs.v> jVar3, dl0.j<com.disney.wdpro.facilityui.fragments.y0> jVar4, dl0.j<LiveConfigurations> jVar5, dl0.j<bp.l> jVar6) {
        return new p0(dVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static ns.a c(d dVar, Context context, qs.u uVar, qs.v vVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, LiveConfigurations liveConfigurations, bp.l lVar) {
        return (ns.a) dl0.i.e(dVar.M(context, uVar, vVar, y0Var, liveConfigurations, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ns.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (qs.u) this.facilityLocationRuleProvider.get(), (qs.v) this.facilityStatusRuleProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
