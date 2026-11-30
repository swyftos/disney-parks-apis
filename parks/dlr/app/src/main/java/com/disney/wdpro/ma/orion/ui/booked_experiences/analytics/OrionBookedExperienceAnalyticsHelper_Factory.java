package com.disney.wdpro.ma.orion.ui.booked_experiences.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceAnalyticsHelper_Factory implements tk0.e<OrionBookedExperienceAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<OrionBookedExperienceHalfStackSListHelper> orionExperienceSListHelperProvider;
    private final j<OrionStandbyTypeResolver> orionStandbyTypeResolverProvider;
    private final j<OrionBookedExperienceHalfStackProductStringHelper> productStringHelperProvider;
    private final j<x> timeProvider;

    private OrionBookedExperienceAnalyticsHelper_Factory(j<OrionBookedExperienceHalfStackProductStringHelper> jVar, j<x> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<OrionBookedExperienceHalfStackSListHelper> jVar4, j<k> jVar5, j<OrionStandbyTypeResolver> jVar6, j<OrionGlobalCtaAnalyticsHelper> jVar7) {
        this.productStringHelperProvider = jVar;
        this.timeProvider = jVar2;
        this.analyticsSearchDataFactoryProvider = jVar3;
        this.orionExperienceSListHelperProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.orionStandbyTypeResolverProvider = jVar6;
        this.globalCtaAnalyticsHelperProvider = jVar7;
    }

    public static OrionBookedExperienceAnalyticsHelper_Factory create(j<OrionBookedExperienceHalfStackProductStringHelper> jVar, j<x> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<OrionBookedExperienceHalfStackSListHelper> jVar4, j<k> jVar5, j<OrionStandbyTypeResolver> jVar6, j<OrionGlobalCtaAnalyticsHelper> jVar7) {
        return new OrionBookedExperienceAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static OrionBookedExperienceAnalyticsHelper newInstance(OrionBookedExperienceHalfStackProductStringHelper orionBookedExperienceHalfStackProductStringHelper, x xVar, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionBookedExperienceHalfStackSListHelper orionBookedExperienceHalfStackSListHelper, k kVar, OrionStandbyTypeResolver orionStandbyTypeResolver, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        return new OrionBookedExperienceAnalyticsHelper(orionBookedExperienceHalfStackProductStringHelper, xVar, mAAnalyticsSearchDataFactory, orionBookedExperienceHalfStackSListHelper, kVar, orionStandbyTypeResolver, orionGlobalCtaAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookedExperienceAnalyticsHelper m16get() {
        return newInstance((OrionBookedExperienceHalfStackProductStringHelper) this.productStringHelperProvider.get(), (x) this.timeProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (OrionBookedExperienceHalfStackSListHelper) this.orionExperienceSListHelperProvider.get(), (k) this.analyticsHelperProvider.get(), (OrionStandbyTypeResolver) this.orionStandbyTypeResolverProvider.get(), (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
