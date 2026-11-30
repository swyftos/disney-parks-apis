package xt;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.r;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h implements dl0.e<g> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<v> facilityStatusRuleProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final dl0.j<r> mapConfigurationProvider;
    private final dl0.j<zt.a> tileProvider;

    private h(dl0.j<com.disney.wdpro.commons.monitor.l> jVar, dl0.j<r> jVar2, dl0.j<zt.a> jVar3, dl0.j<v> jVar4, dl0.j<qm.j> jVar5, dl0.j<Context> jVar6, dl0.j<LiveConfigurations> jVar7) {
        this.locationMonitorProvider = jVar;
        this.mapConfigurationProvider = jVar2;
        this.tileProvider = jVar3;
        this.facilityStatusRuleProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.contextProvider = jVar6;
        this.liveConfigurationsProvider = jVar7;
    }

    public static h a(dl0.j<com.disney.wdpro.commons.monitor.l> jVar, dl0.j<r> jVar2, dl0.j<zt.a> jVar3, dl0.j<v> jVar4, dl0.j<qm.j> jVar5, dl0.j<Context> jVar6, dl0.j<LiveConfigurations> jVar7) {
        return new h(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static g c(com.disney.wdpro.commons.monitor.l lVar, r rVar, zt.a aVar, v vVar, qm.j jVar, Context context, LiveConfigurations liveConfigurations) {
        return new g(lVar, rVar, aVar, vVar, jVar, context, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (r) this.mapConfigurationProvider.get(), (zt.a) this.tileProvider.get(), (v) this.facilityStatusRuleProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
