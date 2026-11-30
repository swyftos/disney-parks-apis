package com.disney.wdpro.ma.detail.ui.detail.standard;

import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepository;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import com.disney.wdpro.ma.detail.ui.detail.standard.analytics.MAParkPassDetailsAnalyticsHelper;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAStandardParkPassDetailsViewModel_Factory implements dl0.e<MAStandardParkPassDetailsViewModel> {
    private final j<MAParkPassDetailsAnalyticsHelper> analyticsHelperProvider;
    private final j<PassDetailsContentRepository> contentRepositoryProvider;
    private final j<n> crashHelperProvider;
    private final j<DetailsEntitlementRepository> entitlementRepositoryProvider;
    private final j<MAParkPassDetailsViewTypeFactory> viewTypesFactoryProvider;

    private MAStandardParkPassDetailsViewModel_Factory(j<PassDetailsContentRepository> jVar, j<DetailsEntitlementRepository> jVar2, j<MAParkPassDetailsViewTypeFactory> jVar3, j<MAParkPassDetailsAnalyticsHelper> jVar4, j<n> jVar5) {
        this.contentRepositoryProvider = jVar;
        this.entitlementRepositoryProvider = jVar2;
        this.viewTypesFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static MAStandardParkPassDetailsViewModel_Factory create(j<PassDetailsContentRepository> jVar, j<DetailsEntitlementRepository> jVar2, j<MAParkPassDetailsViewTypeFactory> jVar3, j<MAParkPassDetailsAnalyticsHelper> jVar4, j<n> jVar5) {
        return new MAStandardParkPassDetailsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MAStandardParkPassDetailsViewModel newInstance(PassDetailsContentRepository passDetailsContentRepository, DetailsEntitlementRepository detailsEntitlementRepository, MAParkPassDetailsViewTypeFactory mAParkPassDetailsViewTypeFactory, MAParkPassDetailsAnalyticsHelper mAParkPassDetailsAnalyticsHelper, n nVar) {
        return new MAStandardParkPassDetailsViewModel(passDetailsContentRepository, detailsEntitlementRepository, mAParkPassDetailsViewTypeFactory, mAParkPassDetailsAnalyticsHelper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAStandardParkPassDetailsViewModel m140get() {
        return newInstance((PassDetailsContentRepository) this.contentRepositoryProvider.get(), (DetailsEntitlementRepository) this.entitlementRepositoryProvider.get(), (MAParkPassDetailsViewTypeFactory) this.viewTypesFactoryProvider.get(), (MAParkPassDetailsAnalyticsHelper) this.analyticsHelperProvider.get(), (n) this.crashHelperProvider.get());
    }
}
