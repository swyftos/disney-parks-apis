package com.disney.wdpro.opp.dine.mvvm.home.data;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderFiltersRepositoryImpl_Factory implements e<MobileOrderFiltersRepositoryImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderHomeResourceWrapper> localCopyProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<HomeScreenUtils> utilsProvider;

    private MobileOrderFiltersRepositoryImpl_Factory(j<MobileOrderCopyProvider> jVar, j<MobileOrderHomeResourceWrapper> jVar2, j<OppConfiguration> jVar3, j<HomeScreenUtils> jVar4) {
        this.copyProvider = jVar;
        this.localCopyProvider = jVar2;
        this.oppConfigurationProvider = jVar3;
        this.utilsProvider = jVar4;
    }

    public static MobileOrderFiltersRepositoryImpl_Factory create(j<MobileOrderCopyProvider> jVar, j<MobileOrderHomeResourceWrapper> jVar2, j<OppConfiguration> jVar3, j<HomeScreenUtils> jVar4) {
        return new MobileOrderFiltersRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MobileOrderFiltersRepositoryImpl newInstance(MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper, OppConfiguration oppConfiguration, HomeScreenUtils homeScreenUtils) {
        return new MobileOrderFiltersRepositoryImpl(mobileOrderCopyProvider, mobileOrderHomeResourceWrapper, oppConfiguration, homeScreenUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFiltersRepositoryImpl m142get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderHomeResourceWrapper) this.localCopyProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (HomeScreenUtils) this.utilsProvider.get());
    }
}
