package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepository;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.analytics.MANonStandardDetailsAnalyticsHelper;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardPassDetailsViewModel_Factory implements tk0.e<MANonStandardPassDetailsViewModel> {
    private final tk0.j<MANonStandardDetailsAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<PassDetailsContentRepository> contentRepositoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<DetailsEntitlementRepository> entitlementRepositoryProvider;
    private final tk0.j<l> facilityRepositoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.k> facilityTypeContainerProvider;
    private final tk0.j<MANonStandardDetailsVariantProvider> nonStandardVariantProvider;

    private MANonStandardPassDetailsViewModel_Factory(tk0.j<PassDetailsContentRepository> jVar, tk0.j<DetailsEntitlementRepository> jVar2, tk0.j<MANonStandardDetailsVariantProvider> jVar3, tk0.j<l> jVar4, tk0.j<com.disney.wdpro.facilityui.manager.k> jVar5, tk0.j<MANonStandardDetailsAnalyticsHelper> jVar6, tk0.j<o> jVar7) {
        this.contentRepositoryProvider = jVar;
        this.entitlementRepositoryProvider = jVar2;
        this.nonStandardVariantProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.facilityTypeContainerProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static MANonStandardPassDetailsViewModel_Factory create(tk0.j<PassDetailsContentRepository> jVar, tk0.j<DetailsEntitlementRepository> jVar2, tk0.j<MANonStandardDetailsVariantProvider> jVar3, tk0.j<l> jVar4, tk0.j<com.disney.wdpro.facilityui.manager.k> jVar5, tk0.j<MANonStandardDetailsAnalyticsHelper> jVar6, tk0.j<o> jVar7) {
        return new MANonStandardPassDetailsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MANonStandardPassDetailsViewModel newInstance(PassDetailsContentRepository passDetailsContentRepository, DetailsEntitlementRepository detailsEntitlementRepository, MANonStandardDetailsVariantProvider mANonStandardDetailsVariantProvider, l lVar, com.disney.wdpro.facilityui.manager.k kVar, MANonStandardDetailsAnalyticsHelper mANonStandardDetailsAnalyticsHelper, o oVar) {
        return new MANonStandardPassDetailsViewModel(passDetailsContentRepository, detailsEntitlementRepository, mANonStandardDetailsVariantProvider, lVar, kVar, mANonStandardDetailsAnalyticsHelper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANonStandardPassDetailsViewModel m117get() {
        return newInstance((PassDetailsContentRepository) this.contentRepositoryProvider.get(), (DetailsEntitlementRepository) this.entitlementRepositoryProvider.get(), (MANonStandardDetailsVariantProvider) this.nonStandardVariantProvider.get(), (l) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facilityTypeContainerProvider.get(), (MANonStandardDetailsAnalyticsHelper) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
