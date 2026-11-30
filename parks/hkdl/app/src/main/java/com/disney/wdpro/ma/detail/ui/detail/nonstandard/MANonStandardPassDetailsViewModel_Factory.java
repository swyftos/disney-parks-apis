package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepository;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.analytics.MANonStandardDetailsAnalyticsHelper;
import js.m;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardPassDetailsViewModel_Factory implements dl0.e<MANonStandardPassDetailsViewModel> {
    private final dl0.j<MANonStandardDetailsAnalyticsHelper> analyticsHelperProvider;
    private final dl0.j<PassDetailsContentRepository> contentRepositoryProvider;
    private final dl0.j<n> crashHelperProvider;
    private final dl0.j<DetailsEntitlementRepository> entitlementRepositoryProvider;
    private final dl0.j<m> facilityRepositoryProvider;
    private final dl0.j<qt.j> facilityTypeContainerProvider;
    private final dl0.j<MANonStandardDetailsVariantProvider> nonStandardVariantProvider;

    private MANonStandardPassDetailsViewModel_Factory(dl0.j<PassDetailsContentRepository> jVar, dl0.j<DetailsEntitlementRepository> jVar2, dl0.j<MANonStandardDetailsVariantProvider> jVar3, dl0.j<m> jVar4, dl0.j<qt.j> jVar5, dl0.j<MANonStandardDetailsAnalyticsHelper> jVar6, dl0.j<n> jVar7) {
        this.contentRepositoryProvider = jVar;
        this.entitlementRepositoryProvider = jVar2;
        this.nonStandardVariantProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.facilityTypeContainerProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static MANonStandardPassDetailsViewModel_Factory create(dl0.j<PassDetailsContentRepository> jVar, dl0.j<DetailsEntitlementRepository> jVar2, dl0.j<MANonStandardDetailsVariantProvider> jVar3, dl0.j<m> jVar4, dl0.j<qt.j> jVar5, dl0.j<MANonStandardDetailsAnalyticsHelper> jVar6, dl0.j<n> jVar7) {
        return new MANonStandardPassDetailsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MANonStandardPassDetailsViewModel newInstance(PassDetailsContentRepository passDetailsContentRepository, DetailsEntitlementRepository detailsEntitlementRepository, MANonStandardDetailsVariantProvider mANonStandardDetailsVariantProvider, m mVar, qt.j jVar, MANonStandardDetailsAnalyticsHelper mANonStandardDetailsAnalyticsHelper, n nVar) {
        return new MANonStandardPassDetailsViewModel(passDetailsContentRepository, detailsEntitlementRepository, mANonStandardDetailsVariantProvider, mVar, jVar, mANonStandardDetailsAnalyticsHelper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANonStandardPassDetailsViewModel m117get() {
        return newInstance((PassDetailsContentRepository) this.contentRepositoryProvider.get(), (DetailsEntitlementRepository) this.entitlementRepositoryProvider.get(), (MANonStandardDetailsVariantProvider) this.nonStandardVariantProvider.get(), (m) this.facilityRepositoryProvider.get(), (qt.j) this.facilityTypeContainerProvider.get(), (MANonStandardDetailsAnalyticsHelper) this.analyticsHelperProvider.get(), (n) this.crashHelperProvider.get());
    }
}
