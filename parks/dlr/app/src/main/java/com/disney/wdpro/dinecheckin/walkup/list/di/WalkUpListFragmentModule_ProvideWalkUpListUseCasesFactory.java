package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.walkup.list.use_cases.SplitWalkUpLocationsByGeofenceUseCase;
import com.disney.wdpro.dinecheckin.walkup.list.use_cases.WalkUpListUseCases;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_ProvideWalkUpListUseCasesFactory implements e<WalkUpListUseCases> {
    private final j<GetWalkUpWaitTimeTextUseCase> getWalkUpWaitTimeTextUseCaseProvider;
    private final WalkUpListFragmentModule module;
    private final j<SplitWalkUpLocationsByGeofenceUseCase> splitWalkUpLocationsByGeofenceUseCaseProvider;

    private WalkUpListFragmentModule_ProvideWalkUpListUseCasesFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<GetWalkUpWaitTimeTextUseCase> jVar, j<SplitWalkUpLocationsByGeofenceUseCase> jVar2) {
        this.module = walkUpListFragmentModule;
        this.getWalkUpWaitTimeTextUseCaseProvider = jVar;
        this.splitWalkUpLocationsByGeofenceUseCaseProvider = jVar2;
    }

    public static WalkUpListFragmentModule_ProvideWalkUpListUseCasesFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<GetWalkUpWaitTimeTextUseCase> jVar, j<SplitWalkUpLocationsByGeofenceUseCase> jVar2) {
        return new WalkUpListFragmentModule_ProvideWalkUpListUseCasesFactory(walkUpListFragmentModule, jVar, jVar2);
    }

    public static WalkUpListUseCases provideWalkUpListUseCases(WalkUpListFragmentModule walkUpListFragmentModule, GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase, SplitWalkUpLocationsByGeofenceUseCase splitWalkUpLocationsByGeofenceUseCase) {
        return (WalkUpListUseCases) i.e(walkUpListFragmentModule.provideWalkUpListUseCases(getWalkUpWaitTimeTextUseCase, splitWalkUpLocationsByGeofenceUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListUseCases m200get() {
        return provideWalkUpListUseCases(this.module, (GetWalkUpWaitTimeTextUseCase) this.getWalkUpWaitTimeTextUseCaseProvider.get(), (SplitWalkUpLocationsByGeofenceUseCase) this.splitWalkUpLocationsByGeofenceUseCaseProvider.get());
    }
}
