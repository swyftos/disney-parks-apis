package com.disney.wdpro.opp.dine.mvvm.warning.di;

import com.disney.wdpro.opp.dine.mvvm.warning.domain.GetAlcoholWarningCopyUseCase;
import com.disney.wdpro.opp.dine.mvvm.warning.domain.GetAlcoholWarningCopyUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderAlcoholWarningActivityModule_ProvideGetAlcoholWarningCopyUseCaseFactory implements e<GetAlcoholWarningCopyUseCase> {
    private final j<GetAlcoholWarningCopyUseCaseImpl> implProvider;
    private final MobileOrderAlcoholWarningActivityModule module;

    private MobileOrderAlcoholWarningActivityModule_ProvideGetAlcoholWarningCopyUseCaseFactory(MobileOrderAlcoholWarningActivityModule mobileOrderAlcoholWarningActivityModule, j<GetAlcoholWarningCopyUseCaseImpl> jVar) {
        this.module = mobileOrderAlcoholWarningActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderAlcoholWarningActivityModule_ProvideGetAlcoholWarningCopyUseCaseFactory create(MobileOrderAlcoholWarningActivityModule mobileOrderAlcoholWarningActivityModule, j<GetAlcoholWarningCopyUseCaseImpl> jVar) {
        return new MobileOrderAlcoholWarningActivityModule_ProvideGetAlcoholWarningCopyUseCaseFactory(mobileOrderAlcoholWarningActivityModule, jVar);
    }

    public static GetAlcoholWarningCopyUseCase provideGetAlcoholWarningCopyUseCase(MobileOrderAlcoholWarningActivityModule mobileOrderAlcoholWarningActivityModule, GetAlcoholWarningCopyUseCaseImpl getAlcoholWarningCopyUseCaseImpl) {
        return (GetAlcoholWarningCopyUseCase) i.e(mobileOrderAlcoholWarningActivityModule.provideGetAlcoholWarningCopyUseCase(getAlcoholWarningCopyUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetAlcoholWarningCopyUseCase m324get() {
        return provideGetAlcoholWarningCopyUseCase(this.module, (GetAlcoholWarningCopyUseCaseImpl) this.implProvider.get());
    }
}
