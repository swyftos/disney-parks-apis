package com.disney.wdpro.opp.dine.mvvm.home.data;

import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.GetAvailabilityApi;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderLocationsRepositoryImpl_Factory implements e<MobileOrderLocationsRepositoryImpl> {
    private final j<GetAvailabilityApi> apiClientProvider;
    private final j<HomeScreenDao> daoProvider;
    private final j<MobileOrderHomeListEventRecorder> eventRecorderProvider;
    private final j<p> facilityManagerProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<HomeScreenUtils> utilsProvider;

    private MobileOrderLocationsRepositoryImpl_Factory(j<OppConfiguration> jVar, j<p> jVar2, j<GetAvailabilityApi> jVar3, j<HomeScreenDao> jVar4, j<MobileOrderLiveConfigurations> jVar5, j<MobileOrderHomeListEventRecorder> jVar6, j<HomeScreenUtils> jVar7) {
        this.oppConfigurationProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.apiClientProvider = jVar3;
        this.daoProvider = jVar4;
        this.mobileOrderLiveConfigurationsProvider = jVar5;
        this.eventRecorderProvider = jVar6;
        this.utilsProvider = jVar7;
    }

    public static MobileOrderLocationsRepositoryImpl_Factory create(j<OppConfiguration> jVar, j<p> jVar2, j<GetAvailabilityApi> jVar3, j<HomeScreenDao> jVar4, j<MobileOrderLiveConfigurations> jVar5, j<MobileOrderHomeListEventRecorder> jVar6, j<HomeScreenUtils> jVar7) {
        return new MobileOrderLocationsRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MobileOrderLocationsRepositoryImpl newInstance(OppConfiguration oppConfiguration, p pVar, GetAvailabilityApi getAvailabilityApi, HomeScreenDao homeScreenDao, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder, HomeScreenUtils homeScreenUtils) {
        return new MobileOrderLocationsRepositoryImpl(oppConfiguration, pVar, getAvailabilityApi, homeScreenDao, mobileOrderLiveConfigurations, mobileOrderHomeListEventRecorder, homeScreenUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderLocationsRepositoryImpl m143get() {
        return newInstance((OppConfiguration) this.oppConfigurationProvider.get(), (p) this.facilityManagerProvider.get(), (GetAvailabilityApi) this.apiClientProvider.get(), (HomeScreenDao) this.daoProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (MobileOrderHomeListEventRecorder) this.eventRecorderProvider.get(), (HomeScreenUtils) this.utilsProvider.get());
    }
}
