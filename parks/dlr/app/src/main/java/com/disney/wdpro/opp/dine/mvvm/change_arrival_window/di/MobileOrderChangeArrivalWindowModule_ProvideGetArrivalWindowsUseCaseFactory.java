package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di;

import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.GetArrivalWindowsByFacilityUseCase;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.GetArrivalWindowsByFacilityUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderChangeArrivalWindowModule_ProvideGetArrivalWindowsUseCaseFactory implements e<GetArrivalWindowsByFacilityUseCase> {
    private final j<GetArrivalWindowsByFacilityUseCaseImpl> implProvider;
    private final MobileOrderChangeArrivalWindowModule module;

    private MobileOrderChangeArrivalWindowModule_ProvideGetArrivalWindowsUseCaseFactory(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, j<GetArrivalWindowsByFacilityUseCaseImpl> jVar) {
        this.module = mobileOrderChangeArrivalWindowModule;
        this.implProvider = jVar;
    }

    public static MobileOrderChangeArrivalWindowModule_ProvideGetArrivalWindowsUseCaseFactory create(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, j<GetArrivalWindowsByFacilityUseCaseImpl> jVar) {
        return new MobileOrderChangeArrivalWindowModule_ProvideGetArrivalWindowsUseCaseFactory(mobileOrderChangeArrivalWindowModule, jVar);
    }

    public static GetArrivalWindowsByFacilityUseCase provideGetArrivalWindowsUseCase(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, GetArrivalWindowsByFacilityUseCaseImpl getArrivalWindowsByFacilityUseCaseImpl) {
        return (GetArrivalWindowsByFacilityUseCase) i.e(mobileOrderChangeArrivalWindowModule.provideGetArrivalWindowsUseCase(getArrivalWindowsByFacilityUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetArrivalWindowsByFacilityUseCase m77get() {
        return provideGetArrivalWindowsUseCase(this.module, (GetArrivalWindowsByFacilityUseCaseImpl) this.implProvider.get());
    }
}
