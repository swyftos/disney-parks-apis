package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepository;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.analytics.MANonStandardDetailsAnalyticsHelper;
import oo.m;

/* JADX INFO: loaded from: classes8.dex */
public final class MANonStandardPassDetailsViewModel_Factory implements jm0.e<MANonStandardPassDetailsViewModel> {
    private final jm0.j<MANonStandardDetailsAnalyticsHelper> analyticsHelperProvider;
    private final jm0.j<PassDetailsContentRepository> contentRepositoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<DetailsEntitlementRepository> entitlementRepositoryProvider;
    private final jm0.j<m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final jm0.j<MANonStandardDetailsVariantProvider> nonStandardVariantProvider;

    private MANonStandardPassDetailsViewModel_Factory(jm0.j<PassDetailsContentRepository> jVar, jm0.j<DetailsEntitlementRepository> jVar2, jm0.j<MANonStandardDetailsVariantProvider> jVar3, jm0.j<m> jVar4, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar5, jm0.j<MANonStandardDetailsAnalyticsHelper> jVar6, jm0.j<o> jVar7) {
        this.contentRepositoryProvider = jVar;
        this.entitlementRepositoryProvider = jVar2;
        this.nonStandardVariantProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.facilityTypeContainerProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static MANonStandardPassDetailsViewModel_Factory create(jm0.j<PassDetailsContentRepository> jVar, jm0.j<DetailsEntitlementRepository> jVar2, jm0.j<MANonStandardDetailsVariantProvider> jVar3, jm0.j<m> jVar4, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar5, jm0.j<MANonStandardDetailsAnalyticsHelper> jVar6, jm0.j<o> jVar7) {
        return new MANonStandardPassDetailsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MANonStandardPassDetailsViewModel newInstance(PassDetailsContentRepository passDetailsContentRepository, DetailsEntitlementRepository detailsEntitlementRepository, MANonStandardDetailsVariantProvider mANonStandardDetailsVariantProvider, m mVar, com.disney.wdpro.facilityui.manager.m mVar2, MANonStandardDetailsAnalyticsHelper mANonStandardDetailsAnalyticsHelper, o oVar) {
        return new MANonStandardPassDetailsViewModel(passDetailsContentRepository, detailsEntitlementRepository, mANonStandardDetailsVariantProvider, mVar, mVar2, mANonStandardDetailsAnalyticsHelper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANonStandardPassDetailsViewModel m117get() {
        return newInstance((PassDetailsContentRepository) this.contentRepositoryProvider.get(), (DetailsEntitlementRepository) this.entitlementRepositoryProvider.get(), (MANonStandardDetailsVariantProvider) this.nonStandardVariantProvider.get(), (m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), (MANonStandardDetailsAnalyticsHelper) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
