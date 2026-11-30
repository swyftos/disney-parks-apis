package com.disney.wdpro.opp.dine.mvvm.home.presentation.map;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManager;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeMapViewModel_Factory implements tk0.e<MobileOrderHomeMapViewModel> {
    private final tk0.j<MobileOrderHomeMapAnalyticsManager> analyticsManagerProvider;
    private final tk0.j<MobileOrderCopyProvider> copyProvider;
    private final tk0.j<yp.b> dispatcherProvider;
    private final tk0.j<MobileOrderHomeUseCases> useCasesProvider;

    private MobileOrderHomeMapViewModel_Factory(tk0.j<MobileOrderHomeUseCases> jVar, tk0.j<yp.b> jVar2, tk0.j<MobileOrderCopyProvider> jVar3, tk0.j<MobileOrderHomeMapAnalyticsManager> jVar4) {
        this.useCasesProvider = jVar;
        this.dispatcherProvider = jVar2;
        this.copyProvider = jVar3;
        this.analyticsManagerProvider = jVar4;
    }

    public static MobileOrderHomeMapViewModel_Factory create(tk0.j<MobileOrderHomeUseCases> jVar, tk0.j<yp.b> jVar2, tk0.j<MobileOrderCopyProvider> jVar3, tk0.j<MobileOrderHomeMapAnalyticsManager> jVar4) {
        return new MobileOrderHomeMapViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MobileOrderHomeMapViewModel newInstance(MobileOrderHomeUseCases mobileOrderHomeUseCases, yp.b bVar, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderHomeMapAnalyticsManager mobileOrderHomeMapAnalyticsManager) {
        return new MobileOrderHomeMapViewModel(mobileOrderHomeUseCases, bVar, mobileOrderCopyProvider, mobileOrderHomeMapAnalyticsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeMapViewModel m181get() {
        return newInstance((MobileOrderHomeUseCases) this.useCasesProvider.get(), (yp.b) this.dispatcherProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderHomeMapAnalyticsManager) this.analyticsManagerProvider.get());
    }
}
