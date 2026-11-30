package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsUseCases;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsViewModel_Factory implements e<MobileOrderFinderDetailsViewModel> {
    private final j<yp.b> dispatcherProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<MobileOrderFinderDetailsUseCases> useCasesProvider;

    private MobileOrderFinderDetailsViewModel_Factory(j<yp.b> jVar, j<MobileOrderLiveConfigurations> jVar2, j<MobileOrderCopyProvider> jVar3, j<OppTimeFormatter> jVar4, j<MobileOrderFinderDetailsUseCases> jVar5) {
        this.dispatcherProvider = jVar;
        this.mobileOrderLiveConfigurationsProvider = jVar2;
        this.mobileOrderCopyProvider = jVar3;
        this.oppTimeFormatterProvider = jVar4;
        this.useCasesProvider = jVar5;
    }

    public static MobileOrderFinderDetailsViewModel_Factory create(j<yp.b> jVar, j<MobileOrderLiveConfigurations> jVar2, j<MobileOrderCopyProvider> jVar3, j<OppTimeFormatter> jVar4, j<MobileOrderFinderDetailsUseCases> jVar5) {
        return new MobileOrderFinderDetailsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderFinderDetailsViewModel newInstance(yp.b bVar, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, MobileOrderCopyProvider mobileOrderCopyProvider, OppTimeFormatter oppTimeFormatter, MobileOrderFinderDetailsUseCases mobileOrderFinderDetailsUseCases) {
        return new MobileOrderFinderDetailsViewModel(bVar, mobileOrderLiveConfigurations, mobileOrderCopyProvider, oppTimeFormatter, mobileOrderFinderDetailsUseCases);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFinderDetailsViewModel m309get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (MobileOrderFinderDetailsUseCases) this.useCasesProvider.get());
    }
}
