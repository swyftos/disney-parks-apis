package com.disney.wdpro.ma.orion.ui.experiences.dining.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDiningExperienceAnalyticsHelper_Factory implements e<OrionDiningExperienceAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<OrionDiningExperienceSListHelper> orionDiningExperienceSListHelperProvider;
    private final j<OrionExperienceProductStringHelper> productStringHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> searchDataFactoryProvider;
    private final j<x> timeProvider;

    private OrionDiningExperienceAnalyticsHelper_Factory(j<MAAnalyticsSearchDataFactory> jVar, j<x> jVar2, j<k> jVar3, j<OrionDiningExperienceSListHelper> jVar4, j<OrionExperienceProductStringHelper> jVar5, j<OrionGlobalCtaAnalyticsHelper> jVar6) {
        this.searchDataFactoryProvider = jVar;
        this.timeProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.orionDiningExperienceSListHelperProvider = jVar4;
        this.productStringHelperProvider = jVar5;
        this.globalCtaAnalyticsHelperProvider = jVar6;
    }

    public static OrionDiningExperienceAnalyticsHelper_Factory create(j<MAAnalyticsSearchDataFactory> jVar, j<x> jVar2, j<k> jVar3, j<OrionDiningExperienceSListHelper> jVar4, j<OrionExperienceProductStringHelper> jVar5, j<OrionGlobalCtaAnalyticsHelper> jVar6) {
        return new OrionDiningExperienceAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionDiningExperienceAnalyticsHelper newInstance(MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, x xVar, k kVar, OrionDiningExperienceSListHelper orionDiningExperienceSListHelper, OrionExperienceProductStringHelper orionExperienceProductStringHelper, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        return new OrionDiningExperienceAnalyticsHelper(mAAnalyticsSearchDataFactory, xVar, kVar, orionDiningExperienceSListHelper, orionExperienceProductStringHelper, orionGlobalCtaAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDiningExperienceAnalyticsHelper m291get() {
        return newInstance((MAAnalyticsSearchDataFactory) this.searchDataFactoryProvider.get(), (x) this.timeProvider.get(), (k) this.analyticsHelperProvider.get(), (OrionDiningExperienceSListHelper) this.orionDiningExperienceSListHelperProvider.get(), (OrionExperienceProductStringHelper) this.productStringHelperProvider.get(), (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
