package com.disney.wdpro.opp.dine.mvvm.home.presentation.map;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManager;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeMapViewModel_Factory implements jm0.e<MobileOrderHomeMapViewModel> {
    private final jm0.j<MobileOrderHomeMapAnalyticsManager> analyticsManagerProvider;
    private final jm0.j<MobileOrderCopyProvider> copyProvider;
    private final jm0.j<oq.b> dispatcherProvider;
    private final jm0.j<MobileOrderHomeUseCases> useCasesProvider;

    private MobileOrderHomeMapViewModel_Factory(jm0.j<MobileOrderHomeUseCases> jVar, jm0.j<oq.b> jVar2, jm0.j<MobileOrderCopyProvider> jVar3, jm0.j<MobileOrderHomeMapAnalyticsManager> jVar4) {
        this.useCasesProvider = jVar;
        this.dispatcherProvider = jVar2;
        this.copyProvider = jVar3;
        this.analyticsManagerProvider = jVar4;
    }

    public static MobileOrderHomeMapViewModel_Factory create(jm0.j<MobileOrderHomeUseCases> jVar, jm0.j<oq.b> jVar2, jm0.j<MobileOrderCopyProvider> jVar3, jm0.j<MobileOrderHomeMapAnalyticsManager> jVar4) {
        return new MobileOrderHomeMapViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MobileOrderHomeMapViewModel newInstance(MobileOrderHomeUseCases mobileOrderHomeUseCases, oq.b bVar, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderHomeMapAnalyticsManager mobileOrderHomeMapAnalyticsManager) {
        return new MobileOrderHomeMapViewModel(mobileOrderHomeUseCases, bVar, mobileOrderCopyProvider, mobileOrderHomeMapAnalyticsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeMapViewModel m181get() {
        return newInstance((MobileOrderHomeUseCases) this.useCasesProvider.get(), (oq.b) this.dispatcherProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderHomeMapAnalyticsManager) this.analyticsManagerProvider.get());
    }
}
