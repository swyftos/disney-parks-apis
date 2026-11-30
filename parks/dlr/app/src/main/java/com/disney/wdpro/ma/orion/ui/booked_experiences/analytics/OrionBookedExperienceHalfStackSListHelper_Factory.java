package com.disney.wdpro.ma.orion.ui.booked_experiences.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceHalfStackSListHelper_Factory implements tk0.e<OrionBookedExperienceHalfStackSListHelper> {
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionStandbyTypeResolver> orionStandbyTypeResolverProvider;
    private final j<x> timeProvider;

    private OrionBookedExperienceHalfStackSListHelper_Factory(j<MAAnalyticsSearchDataFactory> jVar, j<o> jVar2, j<x> jVar3, j<OrionStandbyTypeResolver> jVar4) {
        this.analyticsSearchDataFactoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.timeProvider = jVar3;
        this.orionStandbyTypeResolverProvider = jVar4;
    }

    public static OrionBookedExperienceHalfStackSListHelper_Factory create(j<MAAnalyticsSearchDataFactory> jVar, j<o> jVar2, j<x> jVar3, j<OrionStandbyTypeResolver> jVar4) {
        return new OrionBookedExperienceHalfStackSListHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionBookedExperienceHalfStackSListHelper newInstance(MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, o oVar, x xVar, OrionStandbyTypeResolver orionStandbyTypeResolver) {
        return new OrionBookedExperienceHalfStackSListHelper(mAAnalyticsSearchDataFactory, oVar, xVar, orionStandbyTypeResolver);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookedExperienceHalfStackSListHelper m18get() {
        return newInstance((MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (o) this.crashHelperProvider.get(), (x) this.timeProvider.get(), (OrionStandbyTypeResolver) this.orionStandbyTypeResolverProvider.get());
    }
}
