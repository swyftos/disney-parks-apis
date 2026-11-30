package com.disney.wdpro.ma.orion.ui.experiences.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.OrionFlexExperienceToBrcTitleMapper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceSListHelper_Factory implements tk0.e<OrionExperienceSListHelper> {
    private final tk0.j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final tk0.j<OrionFlexExperienceToBrcTitleMapper> brcTitleMapperProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<OrionStandbyTypeResolver> orionStandbyTypeResolverProvider;
    private final tk0.j<x> timeProvider;

    private OrionExperienceSListHelper_Factory(tk0.j<MAAnalyticsSearchDataFactory> jVar, tk0.j<o> jVar2, tk0.j<x> jVar3, tk0.j<OrionStandbyTypeResolver> jVar4, tk0.j<OrionFlexExperienceToBrcTitleMapper> jVar5) {
        this.analyticsSearchDataFactoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.timeProvider = jVar3;
        this.orionStandbyTypeResolverProvider = jVar4;
        this.brcTitleMapperProvider = jVar5;
    }

    public static OrionExperienceSListHelper_Factory create(tk0.j<MAAnalyticsSearchDataFactory> jVar, tk0.j<o> jVar2, tk0.j<x> jVar3, tk0.j<OrionStandbyTypeResolver> jVar4, tk0.j<OrionFlexExperienceToBrcTitleMapper> jVar5) {
        return new OrionExperienceSListHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionExperienceSListHelper newInstance(MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, o oVar, x xVar, OrionStandbyTypeResolver orionStandbyTypeResolver, OrionFlexExperienceToBrcTitleMapper orionFlexExperienceToBrcTitleMapper) {
        return new OrionExperienceSListHelper(mAAnalyticsSearchDataFactory, oVar, xVar, orionStandbyTypeResolver, orionFlexExperienceToBrcTitleMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperienceSListHelper m255get() {
        return newInstance((MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (o) this.crashHelperProvider.get(), (x) this.timeProvider.get(), (OrionStandbyTypeResolver) this.orionStandbyTypeResolverProvider.get(), (OrionFlexExperienceToBrcTitleMapper) this.brcTitleMapperProvider.get());
    }
}
