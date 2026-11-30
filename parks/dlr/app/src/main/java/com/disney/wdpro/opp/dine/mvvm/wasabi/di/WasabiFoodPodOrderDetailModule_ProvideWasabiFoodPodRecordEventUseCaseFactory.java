package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideWasabiFoodPodRecordEventUseCaseFactory implements e<WasabiFoodPodRecordEventUseCase> {
    private final j<WasabiFoodPodRecordEventUseCaseImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideWasabiFoodPodRecordEventUseCaseFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<WasabiFoodPodRecordEventUseCaseImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideWasabiFoodPodRecordEventUseCaseFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<WasabiFoodPodRecordEventUseCaseImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideWasabiFoodPodRecordEventUseCaseFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static WasabiFoodPodRecordEventUseCase provideWasabiFoodPodRecordEventUseCase(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, WasabiFoodPodRecordEventUseCaseImpl wasabiFoodPodRecordEventUseCaseImpl) {
        return (WasabiFoodPodRecordEventUseCase) i.e(wasabiFoodPodOrderDetailModule.provideWasabiFoodPodRecordEventUseCase(wasabiFoodPodRecordEventUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiFoodPodRecordEventUseCase m340get() {
        return provideWasabiFoodPodRecordEventUseCase(this.module, (WasabiFoodPodRecordEventUseCaseImpl) this.implProvider.get());
    }
}
