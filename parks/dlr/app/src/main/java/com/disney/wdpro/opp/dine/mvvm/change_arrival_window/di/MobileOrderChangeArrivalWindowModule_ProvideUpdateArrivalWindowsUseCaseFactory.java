package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di;

import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.UpdateArrivalWindowsUseCase;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.UpdateArrivalWindowsUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderChangeArrivalWindowModule_ProvideUpdateArrivalWindowsUseCaseFactory implements e<UpdateArrivalWindowsUseCase> {
    private final j<UpdateArrivalWindowsUseCaseImpl> implProvider;
    private final MobileOrderChangeArrivalWindowModule module;

    private MobileOrderChangeArrivalWindowModule_ProvideUpdateArrivalWindowsUseCaseFactory(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, j<UpdateArrivalWindowsUseCaseImpl> jVar) {
        this.module = mobileOrderChangeArrivalWindowModule;
        this.implProvider = jVar;
    }

    public static MobileOrderChangeArrivalWindowModule_ProvideUpdateArrivalWindowsUseCaseFactory create(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, j<UpdateArrivalWindowsUseCaseImpl> jVar) {
        return new MobileOrderChangeArrivalWindowModule_ProvideUpdateArrivalWindowsUseCaseFactory(mobileOrderChangeArrivalWindowModule, jVar);
    }

    public static UpdateArrivalWindowsUseCase provideUpdateArrivalWindowsUseCase(MobileOrderChangeArrivalWindowModule mobileOrderChangeArrivalWindowModule, UpdateArrivalWindowsUseCaseImpl updateArrivalWindowsUseCaseImpl) {
        return (UpdateArrivalWindowsUseCase) i.e(mobileOrderChangeArrivalWindowModule.provideUpdateArrivalWindowsUseCase(updateArrivalWindowsUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdateArrivalWindowsUseCase m79get() {
        return provideUpdateArrivalWindowsUseCase(this.module, (UpdateArrivalWindowsUseCaseImpl) this.implProvider.get());
    }
}
