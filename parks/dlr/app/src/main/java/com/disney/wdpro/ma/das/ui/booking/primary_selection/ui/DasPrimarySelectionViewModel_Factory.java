package com.disney.wdpro.ma.das.ui.booking.primary_selection.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionScreenContentRepository;
import com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics.DasPrimarySelectionAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.factory.DasPrimarySelectionViewTypeFactory;
import com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasPrimarySelectionViewModel_Factory implements tk0.e<DasPrimarySelectionViewModel> {
    private final j<DasPrimarySelectionAnalyticsHelper> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<Class<?>> navigationClassProvider;
    private final j<DasGraphActionControllerWithBackNavigation> screenActionControllerProvider;
    private final j<DasPrimarySelectionScreenContentRepository> screenContentRepositoryProvider;
    private final j<DasSelectedPartyCache> selectedPartyCacheProvider;
    private final j<DasPrimarySelectionViewTypeFactory> viewTypeFactoryProvider;

    private DasPrimarySelectionViewModel_Factory(j<DasPrimarySelectionViewTypeFactory> jVar, j<DasPrimarySelectionScreenContentRepository> jVar2, j<MAFacilityRepository> jVar3, j<DasSelectedPartyCache> jVar4, j<DasGraphActionControllerWithBackNavigation> jVar5, j<Class<?>> jVar6, j<DasPrimarySelectionAnalyticsHelper> jVar7, j<o> jVar8) {
        this.viewTypeFactoryProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.selectedPartyCacheProvider = jVar4;
        this.screenActionControllerProvider = jVar5;
        this.navigationClassProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.crashHelperProvider = jVar8;
    }

    public static DasPrimarySelectionViewModel_Factory create(j<DasPrimarySelectionViewTypeFactory> jVar, j<DasPrimarySelectionScreenContentRepository> jVar2, j<MAFacilityRepository> jVar3, j<DasSelectedPartyCache> jVar4, j<DasGraphActionControllerWithBackNavigation> jVar5, j<Class<?>> jVar6, j<DasPrimarySelectionAnalyticsHelper> jVar7, j<o> jVar8) {
        return new DasPrimarySelectionViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static DasPrimarySelectionViewModel newInstance(DasPrimarySelectionViewTypeFactory dasPrimarySelectionViewTypeFactory, DasPrimarySelectionScreenContentRepository dasPrimarySelectionScreenContentRepository, MAFacilityRepository mAFacilityRepository, DasSelectedPartyCache dasSelectedPartyCache, DasGraphActionControllerWithBackNavigation dasGraphActionControllerWithBackNavigation, Class<?> cls, DasPrimarySelectionAnalyticsHelper dasPrimarySelectionAnalyticsHelper, o oVar) {
        return new DasPrimarySelectionViewModel(dasPrimarySelectionViewTypeFactory, dasPrimarySelectionScreenContentRepository, mAFacilityRepository, dasSelectedPartyCache, dasGraphActionControllerWithBackNavigation, cls, dasPrimarySelectionAnalyticsHelper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPrimarySelectionViewModel m76get() {
        return newInstance((DasPrimarySelectionViewTypeFactory) this.viewTypeFactoryProvider.get(), (DasPrimarySelectionScreenContentRepository) this.screenContentRepositoryProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (DasSelectedPartyCache) this.selectedPartyCacheProvider.get(), (DasGraphActionControllerWithBackNavigation) this.screenActionControllerProvider.get(), (Class) this.navigationClassProvider.get(), (DasPrimarySelectionAnalyticsHelper) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
