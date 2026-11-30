package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsRecordEventUseCaseFactory implements e<MobileOrderFinderDetailsRecordEventUseCase> {
    private final j<MobileOrderFinderDetailsRecordEventUseCaseImpl> implProvider;
    private final MobileOrderFinderDetailsActivityModule module;

    private MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsRecordEventUseCaseFactory(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<MobileOrderFinderDetailsRecordEventUseCaseImpl> jVar) {
        this.module = mobileOrderFinderDetailsActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsRecordEventUseCaseFactory create(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<MobileOrderFinderDetailsRecordEventUseCaseImpl> jVar) {
        return new MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailsRecordEventUseCaseFactory(mobileOrderFinderDetailsActivityModule, jVar);
    }

    public static MobileOrderFinderDetailsRecordEventUseCase provideMobileOrderFinderDetailsRecordEventUseCase(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, MobileOrderFinderDetailsRecordEventUseCaseImpl mobileOrderFinderDetailsRecordEventUseCaseImpl) {
        return (MobileOrderFinderDetailsRecordEventUseCase) i.e(mobileOrderFinderDetailsActivityModule.provideMobileOrderFinderDetailsRecordEventUseCase(mobileOrderFinderDetailsRecordEventUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFinderDetailsRecordEventUseCase m298get() {
        return provideMobileOrderFinderDetailsRecordEventUseCase(this.module, (MobileOrderFinderDetailsRecordEventUseCaseImpl) this.implProvider.get());
    }
}
