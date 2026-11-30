package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di;

import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.GetArrivalWindowsByFacilityUseCase;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.MobileOrderChangeArrivalWindowsUseCases;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.UpdateArrivalWindowsUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderChangeArrivalWindowModule_ProvideChangeArrivalWindowsUseCasesFactory implements e<MobileOrderChangeArrivalWindowsUseCases> {
    private final j<GetArrivalWindowsByFacilityUseCase> getArrivalWindowsByFacilityUseCaseProvider;
    private final MobileOrderChangeArrivalWindowModule module;
    private final j<UpdateArrivalWindowsUseCase> updateArrivalWindowsUseCaseProvider;

    private MobileOrderChangeArrivalWindowModule_ProvideChangeArrivalWindowsUseCasesFactory(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, j<GetArrivalWindowsByFacilityUseCase> jVar, j<UpdateArrivalWindowsUseCase> jVar2) {
        this.module = mobileOrderChangeArrivalWindowModule;
        this.getArrivalWindowsByFacilityUseCaseProvider = jVar;
        this.updateArrivalWindowsUseCaseProvider = jVar2;
    }

    public static MobileOrderChangeArrivalWindowModule_ProvideChangeArrivalWindowsUseCasesFactory create(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, j<GetArrivalWindowsByFacilityUseCase> jVar, j<UpdateArrivalWindowsUseCase> jVar2) {
        return new MobileOrderChangeArrivalWindowModule_ProvideChangeArrivalWindowsUseCasesFactory(mobileOrderChangeArrivalWindowModule, jVar, jVar2);
    }

    public static MobileOrderChangeArrivalWindowsUseCases provideChangeArrivalWindowsUseCases(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, GetArrivalWindowsByFacilityUseCase getArrivalWindowsByFacilityUseCase, UpdateArrivalWindowsUseCase updateArrivalWindowsUseCase) {
        return (MobileOrderChangeArrivalWindowsUseCases) i.e(mobileOrderChangeArrivalWindowModule.provideChangeArrivalWindowsUseCases(getArrivalWindowsByFacilityUseCase, updateArrivalWindowsUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderChangeArrivalWindowsUseCases m76get() {
        return provideChangeArrivalWindowsUseCases(this.module, (GetArrivalWindowsByFacilityUseCase) this.getArrivalWindowsByFacilityUseCaseProvider.get(), (UpdateArrivalWindowsUseCase) this.updateArrivalWindowsUseCaseProvider.get());
    }
}
