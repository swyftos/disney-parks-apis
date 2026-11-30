package com.disney.wdpro.dlr.settings;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.fragments.r3;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DLRConfig_Factory implements tk0.e<DLRConfig> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<r3> dinePinBubbleCtaProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<com.disney.wdpro.park.settings.t> parkLibEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.park.helpers.p> segmentationHelperProvider;
    private final tk0.j<com.disney.wdpro.park.monitor.j> speedMonitorProvider;
    private final tk0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private DLRConfig_Factory(tk0.j<com.disney.wdpro.commons.n> jVar, tk0.j<TicketsAndPassesConfiguration> jVar2, tk0.j<com.disney.wdpro.park.monitor.j> jVar3, tk0.j<Context> jVar4, tk0.j<r3> jVar5, tk0.j<yn.i> jVar6, tk0.j<com.disney.wdpro.analytics.k> jVar7, tk0.j<LiveConfigurations> jVar8, tk0.j<com.disney.wdpro.park.settings.t> jVar9, tk0.j<com.disney.wdpro.commons.utils.l> jVar10, tk0.j<com.disney.wdpro.analytics.o> jVar11, tk0.j<com.disney.wdpro.park.helpers.p> jVar12, tk0.j<GlobalResourceManager> jVar13) {
        this.parkAppConfigurationProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
        this.speedMonitorProvider = jVar3;
        this.contextProvider = jVar4;
        this.dinePinBubbleCtaProvider = jVar5;
        this.experienceRepositoryProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.liveConfigurationsProvider = jVar8;
        this.parkLibEnvironmentProvider = jVar9;
        this.glueTextUtilProvider = jVar10;
        this.crashHelperProvider = jVar11;
        this.segmentationHelperProvider = jVar12;
        this.globalResourceManagerProvider = jVar13;
    }

    public static DLRConfig_Factory create(tk0.j<com.disney.wdpro.commons.n> jVar, tk0.j<TicketsAndPassesConfiguration> jVar2, tk0.j<com.disney.wdpro.park.monitor.j> jVar3, tk0.j<Context> jVar4, tk0.j<r3> jVar5, tk0.j<yn.i> jVar6, tk0.j<com.disney.wdpro.analytics.k> jVar7, tk0.j<LiveConfigurations> jVar8, tk0.j<com.disney.wdpro.park.settings.t> jVar9, tk0.j<com.disney.wdpro.commons.utils.l> jVar10, tk0.j<com.disney.wdpro.analytics.o> jVar11, tk0.j<com.disney.wdpro.park.helpers.p> jVar12, tk0.j<GlobalResourceManager> jVar13) {
        return new DLRConfig_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static DLRConfig newInstance(com.disney.wdpro.commons.n nVar, sk0.a<TicketsAndPassesConfiguration> aVar, sk0.a<com.disney.wdpro.park.monitor.j> aVar2, Context context, r3 r3Var, yn.i iVar, com.disney.wdpro.analytics.k kVar, LiveConfigurations liveConfigurations, com.disney.wdpro.park.settings.t tVar, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.helpers.p pVar, GlobalResourceManager globalResourceManager) {
        return new DLRConfig(nVar, aVar, aVar2, context, r3Var, iVar, kVar, liveConfigurations, tVar, lVar, oVar, pVar, globalResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DLRConfig m259get() {
        return newInstance((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), tk0.d.c(this.ticketsAndPassesConfigurationProvider), tk0.d.c(this.speedMonitorProvider), (Context) this.contextProvider.get(), (r3) this.dinePinBubbleCtaProvider.get(), (yn.i) this.experienceRepositoryProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.park.settings.t) this.parkLibEnvironmentProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.park.helpers.p) this.segmentationHelperProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
