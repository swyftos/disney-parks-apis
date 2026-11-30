package com.disney.wdpro.ma.das.ui.detail.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.detail.DasDetailScreenContent;
import com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.detail.factory.DasDetailViewItemsFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasDetailViewModel_Factory implements tk0.e<DasDetailViewModel> {
    private final j<o> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final j<DasEntitlementDetailRepository> entitlementDetailRepositoryProvider;
    private final j<DasFacilityDetailRepository> facilityDetailRepositoryProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<HkdlDasFacilityLookup> hkdlDasFacilityLookupProvider;
    private final j<MAScreenContentRepository<DasDetailScreenContent>> screenContentRepositoryProvider;
    private final j<DasDetailViewItemsFactory> viewItemsFactoryProvider;

    private DasDetailViewModel_Factory(j<MAScreenContentRepository<DasDetailScreenContent>> jVar, j<DasEntitlementDetailRepository> jVar2, j<MAFacilityRepository> jVar3, j<HkdlDasFacilityLookup> jVar4, j<DasFacilityDetailRepository> jVar5, j<DasDetailViewItemsFactory> jVar6, j<o> jVar7, j<DasDestination> jVar8) {
        this.screenContentRepositoryProvider = jVar;
        this.entitlementDetailRepositoryProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.hkdlDasFacilityLookupProvider = jVar4;
        this.facilityDetailRepositoryProvider = jVar5;
        this.viewItemsFactoryProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.dasDestinationProvider = jVar8;
    }

    public static DasDetailViewModel_Factory create(j<MAScreenContentRepository<DasDetailScreenContent>> jVar, j<DasEntitlementDetailRepository> jVar2, j<MAFacilityRepository> jVar3, j<HkdlDasFacilityLookup> jVar4, j<DasFacilityDetailRepository> jVar5, j<DasDetailViewItemsFactory> jVar6, j<o> jVar7, j<DasDestination> jVar8) {
        return new DasDetailViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static DasDetailViewModel newInstance(MAScreenContentRepository<DasDetailScreenContent> mAScreenContentRepository, DasEntitlementDetailRepository dasEntitlementDetailRepository, MAFacilityRepository mAFacilityRepository, HkdlDasFacilityLookup hkdlDasFacilityLookup, DasFacilityDetailRepository dasFacilityDetailRepository, DasDetailViewItemsFactory dasDetailViewItemsFactory, o oVar, DasDestination dasDestination) {
        return new DasDetailViewModel(mAScreenContentRepository, dasEntitlementDetailRepository, mAFacilityRepository, hkdlDasFacilityLookup, dasFacilityDetailRepository, dasDetailViewItemsFactory, oVar, dasDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDetailViewModel m156get() {
        return newInstance((MAScreenContentRepository) this.screenContentRepositoryProvider.get(), (DasEntitlementDetailRepository) this.entitlementDetailRepositoryProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (HkdlDasFacilityLookup) this.hkdlDasFacilityLookupProvider.get(), (DasFacilityDetailRepository) this.facilityDetailRepositoryProvider.get(), (DasDetailViewItemsFactory) this.viewItemsFactoryProvider.get(), (o) this.crashHelperProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
