package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceSListHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsAnalyticsHelper_Factory implements e<OrionFlexModsReviewDetailsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<String> callingClassProvider;
    private final j<OrionExperienceSListHelper> orionExperienceSListHelperProvider;
    private final j<OrionExperienceProductStringHelper> productStringHelperProvider;
    private final j<x> timeProvider;

    private OrionFlexModsReviewDetailsAnalyticsHelper_Factory(j<OrionExperienceProductStringHelper> jVar, j<x> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<OrionExperienceSListHelper> jVar4, j<k> jVar5, j<String> jVar6) {
        this.productStringHelperProvider = jVar;
        this.timeProvider = jVar2;
        this.analyticsSearchDataFactoryProvider = jVar3;
        this.orionExperienceSListHelperProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.callingClassProvider = jVar6;
    }

    public static OrionFlexModsReviewDetailsAnalyticsHelper_Factory create(j<OrionExperienceProductStringHelper> jVar, j<x> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<OrionExperienceSListHelper> jVar4, j<k> jVar5, j<String> jVar6) {
        return new OrionFlexModsReviewDetailsAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionFlexModsReviewDetailsAnalyticsHelper newInstance(OrionExperienceProductStringHelper orionExperienceProductStringHelper, x xVar, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionExperienceSListHelper orionExperienceSListHelper, k kVar, String str) {
        return new OrionFlexModsReviewDetailsAnalyticsHelper(orionExperienceProductStringHelper, xVar, mAAnalyticsSearchDataFactory, orionExperienceSListHelper, kVar, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewDetailsAnalyticsHelper m321get() {
        return newInstance((OrionExperienceProductStringHelper) this.productStringHelperProvider.get(), (x) this.timeProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (OrionExperienceSListHelper) this.orionExperienceSListHelperProvider.get(), (k) this.analyticsHelperProvider.get(), (String) this.callingClassProvider.get());
    }
}
