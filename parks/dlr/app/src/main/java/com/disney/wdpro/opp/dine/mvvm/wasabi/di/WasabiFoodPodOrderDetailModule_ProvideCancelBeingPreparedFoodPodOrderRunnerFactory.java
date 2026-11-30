package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunner;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunnerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideCancelBeingPreparedFoodPodOrderRunnerFactory implements e<CancelBeingPreparedFoodPodOrderRunner> {
    private final j<CancelBeingPreparedFoodPodOrderRunnerImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideCancelBeingPreparedFoodPodOrderRunnerFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<CancelBeingPreparedFoodPodOrderRunnerImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideCancelBeingPreparedFoodPodOrderRunnerFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<CancelBeingPreparedFoodPodOrderRunnerImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideCancelBeingPreparedFoodPodOrderRunnerFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static CancelBeingPreparedFoodPodOrderRunner provideCancelBeingPreparedFoodPodOrderRunner(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, CancelBeingPreparedFoodPodOrderRunnerImpl cancelBeingPreparedFoodPodOrderRunnerImpl) {
        return (CancelBeingPreparedFoodPodOrderRunner) i.e(wasabiFoodPodOrderDetailModule.provideCancelBeingPreparedFoodPodOrderRunner(cancelBeingPreparedFoodPodOrderRunnerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelBeingPreparedFoodPodOrderRunner m331get() {
        return provideCancelBeingPreparedFoodPodOrderRunner(this.module, (CancelBeingPreparedFoodPodOrderRunnerImpl) this.implProvider.get());
    }
}
