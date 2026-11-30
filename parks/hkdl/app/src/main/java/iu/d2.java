package iu;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d2 implements dl0.e<c2> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<kn0.a0> dataSourceProvider;
    private final dl0.j<xs.a> filterSharedPreferencesWrapperProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;

    private d2(dl0.j<kn0.a0> jVar, dl0.j<qm.j> jVar2, dl0.j<qm.n> jVar3, dl0.j<com.disney.wdpro.commons.monitor.v> jVar4, dl0.j<xs.a> jVar5, dl0.j<LiveConfigurations> jVar6) {
        this.dataSourceProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.reachabilityMonitorProvider = jVar4;
        this.filterSharedPreferencesWrapperProvider = jVar5;
        this.liveConfigurationsProvider = jVar6;
    }

    public static d2 a(dl0.j<kn0.a0> jVar, dl0.j<qm.j> jVar2, dl0.j<qm.n> jVar3, dl0.j<com.disney.wdpro.commons.monitor.v> jVar4, dl0.j<xs.a> jVar5, dl0.j<LiveConfigurations> jVar6) {
        return new d2(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static c2 c(kn0.a0 a0Var, qm.j jVar, qm.n nVar, com.disney.wdpro.commons.monitor.v vVar, xs.a aVar, LiveConfigurations liveConfigurations) {
        return new c2(a0Var, jVar, nVar, vVar, aVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c2 get() {
        return c((kn0.a0) this.dataSourceProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (qm.n) this.crashHelperProvider.get(), (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get(), (xs.a) this.filterSharedPreferencesWrapperProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
