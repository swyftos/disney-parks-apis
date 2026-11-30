package com.disney.wdpro.ma.orion.ui.experiences.dining.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDiningExperienceSListHelper_Factory implements e<OrionDiningExperienceSListHelper> {
    private final j<OrionExperienceAnalyticsHelper> analyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<x> timeProvider;

    private OrionDiningExperienceSListHelper_Factory(j<MAAnalyticsSearchDataFactory> jVar, j<x> jVar2, j<OrionExperienceAnalyticsHelper> jVar3) {
        this.analyticsSearchDataFactoryProvider = jVar;
        this.timeProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static OrionDiningExperienceSListHelper_Factory create(j<MAAnalyticsSearchDataFactory> jVar, j<x> jVar2, j<OrionExperienceAnalyticsHelper> jVar3) {
        return new OrionDiningExperienceSListHelper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionDiningExperienceSListHelper newInstance(MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, x xVar, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper) {
        return new OrionDiningExperienceSListHelper(mAAnalyticsSearchDataFactory, xVar, orionExperienceAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDiningExperienceSListHelper m292get() {
        return newInstance((MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (x) this.timeProvider.get(), (OrionExperienceAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
