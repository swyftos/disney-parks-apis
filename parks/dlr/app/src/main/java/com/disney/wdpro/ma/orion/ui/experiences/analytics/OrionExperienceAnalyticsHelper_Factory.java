package com.disney.wdpro.ma.orion.ui.experiences.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceAnalyticsHelper_Factory implements tk0.e<OrionExperienceAnalyticsHelper> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final tk0.j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final tk0.j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final tk0.j<OrionExperienceSListHelper> orionExperienceSListHelperProvider;
    private final tk0.j<OrionStandbyTypeResolver> orionStandbyTypeResolverProvider;
    private final tk0.j<OrionExperienceProductStringHelper> productStringHelperProvider;
    private final tk0.j<x> timeProvider;

    private OrionExperienceAnalyticsHelper_Factory(tk0.j<OrionExperienceProductStringHelper> jVar, tk0.j<x> jVar2, tk0.j<MAAnalyticsSearchDataFactory> jVar3, tk0.j<OrionExperienceSListHelper> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5, tk0.j<OrionStandbyTypeResolver> jVar6, tk0.j<OrionGlobalCtaAnalyticsHelper> jVar7, tk0.j<MAParkAppConfiguration> jVar8) {
        this.productStringHelperProvider = jVar;
        this.timeProvider = jVar2;
        this.analyticsSearchDataFactoryProvider = jVar3;
        this.orionExperienceSListHelperProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.orionStandbyTypeResolverProvider = jVar6;
        this.globalCtaAnalyticsHelperProvider = jVar7;
        this.maParkAppConfigurationProvider = jVar8;
    }

    public static OrionExperienceAnalyticsHelper_Factory create(tk0.j<OrionExperienceProductStringHelper> jVar, tk0.j<x> jVar2, tk0.j<MAAnalyticsSearchDataFactory> jVar3, tk0.j<OrionExperienceSListHelper> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5, tk0.j<OrionStandbyTypeResolver> jVar6, tk0.j<OrionGlobalCtaAnalyticsHelper> jVar7, tk0.j<MAParkAppConfiguration> jVar8) {
        return new OrionExperienceAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionExperienceAnalyticsHelper newInstance(OrionExperienceProductStringHelper orionExperienceProductStringHelper, x xVar, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionExperienceSListHelper orionExperienceSListHelper, com.disney.wdpro.analytics.k kVar, OrionStandbyTypeResolver orionStandbyTypeResolver, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper, MAParkAppConfiguration mAParkAppConfiguration) {
        return new OrionExperienceAnalyticsHelper(orionExperienceProductStringHelper, xVar, mAAnalyticsSearchDataFactory, orionExperienceSListHelper, kVar, orionStandbyTypeResolver, orionGlobalCtaAnalyticsHelper, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperienceAnalyticsHelper m253get() {
        return newInstance((OrionExperienceProductStringHelper) this.productStringHelperProvider.get(), (x) this.timeProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (OrionExperienceSListHelper) this.orionExperienceSListHelperProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (OrionStandbyTypeResolver) this.orionStandbyTypeResolverProvider.get(), (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get());
    }
}
