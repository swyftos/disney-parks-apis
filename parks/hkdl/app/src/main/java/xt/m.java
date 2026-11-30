package xt;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.r;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m implements dl0.e<l> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<ut.a> clusterRendererHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final dl0.j<r> mapConfigurationProvider;
    private final dl0.j<zt.a> tileProvider;

    private m(dl0.j<com.disney.wdpro.commons.monitor.l> jVar, dl0.j<r> jVar2, dl0.j<zt.a> jVar3, dl0.j<qm.j> jVar4, dl0.j<Context> jVar5, dl0.j<LiveConfigurations> jVar6, dl0.j<ut.a> jVar7) {
        this.locationMonitorProvider = jVar;
        this.mapConfigurationProvider = jVar2;
        this.tileProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.contextProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
        this.clusterRendererHelperProvider = jVar7;
    }

    public static m a(dl0.j<com.disney.wdpro.commons.monitor.l> jVar, dl0.j<r> jVar2, dl0.j<zt.a> jVar3, dl0.j<qm.j> jVar4, dl0.j<Context> jVar5, dl0.j<LiveConfigurations> jVar6, dl0.j<ut.a> jVar7) {
        return new m(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static l c(com.disney.wdpro.commons.monitor.l lVar, r rVar, zt.a aVar, qm.j jVar, Context context, LiveConfigurations liveConfigurations, ut.a aVar2) {
        return new l(lVar, rVar, aVar, jVar, context, liveConfigurations, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (r) this.mapConfigurationProvider.get(), (zt.a) this.tileProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (ut.a) this.clusterRendererHelperProvider.get());
    }
}
