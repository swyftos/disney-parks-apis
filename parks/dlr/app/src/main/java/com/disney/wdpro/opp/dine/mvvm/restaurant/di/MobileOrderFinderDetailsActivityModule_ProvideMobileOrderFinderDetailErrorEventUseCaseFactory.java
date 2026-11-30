package com.disney.wdpro.opp.dine.mvvm.restaurant.di;

import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailErrorEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailErrorEventUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailErrorEventUseCaseFactory implements e<MobileOrderFinderDetailErrorEventUseCase> {
    private final j<MobileOrderFinderDetailErrorEventUseCaseImpl> implProvider;
    private final MobileOrderFinderDetailsActivityModule module;

    private MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailErrorEventUseCaseFactory(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<MobileOrderFinderDetailErrorEventUseCaseImpl> jVar) {
        this.module = mobileOrderFinderDetailsActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailErrorEventUseCaseFactory create(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, j<MobileOrderFinderDetailErrorEventUseCaseImpl> jVar) {
        return new MobileOrderFinderDetailsActivityModule_ProvideMobileOrderFinderDetailErrorEventUseCaseFactory(mobileOrderFinderDetailsActivityModule, jVar);
    }

    public static MobileOrderFinderDetailErrorEventUseCase provideMobileOrderFinderDetailErrorEventUseCase(MobileOrderFinderDetailsActivityModule mobileOrderFinderDetailsActivityModule, MobileOrderFinderDetailErrorEventUseCaseImpl mobileOrderFinderDetailErrorEventUseCaseImpl) {
        return (MobileOrderFinderDetailErrorEventUseCase) i.e(mobileOrderFinderDetailsActivityModule.provideMobileOrderFinderDetailErrorEventUseCase(mobileOrderFinderDetailErrorEventUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFinderDetailErrorEventUseCase m296get() {
        return provideMobileOrderFinderDetailErrorEventUseCase(this.module, (MobileOrderFinderDetailErrorEventUseCaseImpl) this.implProvider.get());
    }
}
