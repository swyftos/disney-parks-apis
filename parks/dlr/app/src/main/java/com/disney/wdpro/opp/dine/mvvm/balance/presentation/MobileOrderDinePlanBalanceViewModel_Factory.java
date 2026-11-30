package com.disney.wdpro.opp.dine.mvvm.balance.presentation;

import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.MobileOrderDinePlanBalanceUseCases;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanBalanceViewModel_Factory implements e<MobileOrderDinePlanBalanceViewModel> {
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<MobileOrderCopyProvider> remoteCopyProvider;
    private final j<MobileOrderDinePlanBalanceUseCases> useCasesProvider;

    private MobileOrderDinePlanBalanceViewModel_Factory(j<OppConfiguration> jVar, j<MobileOrderDinePlanBalanceUseCases> jVar2, j<MobileOrderCopyProvider> jVar3) {
        this.oppConfigurationProvider = jVar;
        this.useCasesProvider = jVar2;
        this.remoteCopyProvider = jVar3;
    }

    public static MobileOrderDinePlanBalanceViewModel_Factory create(j<OppConfiguration> jVar, j<MobileOrderDinePlanBalanceUseCases> jVar2, j<MobileOrderCopyProvider> jVar3) {
        return new MobileOrderDinePlanBalanceViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderDinePlanBalanceViewModel newInstance(OppConfiguration oppConfiguration, MobileOrderDinePlanBalanceUseCases mobileOrderDinePlanBalanceUseCases, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderDinePlanBalanceViewModel(oppConfiguration, mobileOrderDinePlanBalanceUseCases, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanBalanceViewModel m32get() {
        return newInstance((OppConfiguration) this.oppConfigurationProvider.get(), (MobileOrderDinePlanBalanceUseCases) this.useCasesProvider.get(), (MobileOrderCopyProvider) this.remoteCopyProvider.get());
    }
}
