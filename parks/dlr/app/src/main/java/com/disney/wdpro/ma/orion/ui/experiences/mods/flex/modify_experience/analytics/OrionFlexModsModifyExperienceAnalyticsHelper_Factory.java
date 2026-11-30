package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceAnalyticsHelper_Factory implements e<OrionFlexModsModifyExperienceAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<String> callingClassProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<OrionFlexModsModifyExperienceSListHelper> orionFlexModsModifyExperienceSListHelperProvider;
    private final j<OrionStandbyTypeResolver> orionStandbyTypeResolverProvider;
    private final j<OrionExperienceProductStringHelper> productStringHelperProvider;
    private final j<x> timeProvider;

    private OrionFlexModsModifyExperienceAnalyticsHelper_Factory(j<OrionExperienceProductStringHelper> jVar, j<x> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<OrionFlexModsModifyExperienceSListHelper> jVar4, j<k> jVar5, j<OrionStandbyTypeResolver> jVar6, j<String> jVar7, j<OrionGlobalCtaAnalyticsHelper> jVar8) {
        this.productStringHelperProvider = jVar;
        this.timeProvider = jVar2;
        this.analyticsSearchDataFactoryProvider = jVar3;
        this.orionFlexModsModifyExperienceSListHelperProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.orionStandbyTypeResolverProvider = jVar6;
        this.callingClassProvider = jVar7;
        this.globalCtaAnalyticsHelperProvider = jVar8;
    }

    public static OrionFlexModsModifyExperienceAnalyticsHelper_Factory create(j<OrionExperienceProductStringHelper> jVar, j<x> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<OrionFlexModsModifyExperienceSListHelper> jVar4, j<k> jVar5, j<OrionStandbyTypeResolver> jVar6, j<String> jVar7, j<OrionGlobalCtaAnalyticsHelper> jVar8) {
        return new OrionFlexModsModifyExperienceAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionFlexModsModifyExperienceAnalyticsHelper newInstance(OrionExperienceProductStringHelper orionExperienceProductStringHelper, x xVar, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionFlexModsModifyExperienceSListHelper orionFlexModsModifyExperienceSListHelper, k kVar, OrionStandbyTypeResolver orionStandbyTypeResolver, String str, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        return new OrionFlexModsModifyExperienceAnalyticsHelper(orionExperienceProductStringHelper, xVar, mAAnalyticsSearchDataFactory, orionFlexModsModifyExperienceSListHelper, kVar, orionStandbyTypeResolver, str, orionGlobalCtaAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsModifyExperienceAnalyticsHelper m319get() {
        return newInstance((OrionExperienceProductStringHelper) this.productStringHelperProvider.get(), (x) this.timeProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (OrionFlexModsModifyExperienceSListHelper) this.orionFlexModsModifyExperienceSListHelperProvider.get(), (k) this.analyticsHelperProvider.get(), (OrionStandbyTypeResolver) this.orionStandbyTypeResolverProvider.get(), (String) this.callingClassProvider.get(), (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
    }
}
