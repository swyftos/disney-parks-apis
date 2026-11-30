package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.walkup.use_cases.AllowToJoinTheWalkUpListUseCase;
import com.disney.wdpro.dinecheckin.walkup.wait.use_cases.WaitTimeUseCases;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideWaitTimeUseCasesFactory implements e<WaitTimeUseCases> {
    private final j<AllowToJoinTheWalkUpListUseCase> allowToJoinTheWalkUpListUseCaseProvider;
    private final j<GetWalkUpWaitTimeTextUseCase> getWalkUpWaitTimeTextUseCaseProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideWaitTimeUseCasesFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<AllowToJoinTheWalkUpListUseCase> jVar, j<GetWalkUpWaitTimeTextUseCase> jVar2) {
        this.module = waitTimeFragmentModule;
        this.allowToJoinTheWalkUpListUseCaseProvider = jVar;
        this.getWalkUpWaitTimeTextUseCaseProvider = jVar2;
    }

    public static WaitTimeFragmentModule_ProvideWaitTimeUseCasesFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<AllowToJoinTheWalkUpListUseCase> jVar, j<GetWalkUpWaitTimeTextUseCase> jVar2) {
        return new WaitTimeFragmentModule_ProvideWaitTimeUseCasesFactory(waitTimeFragmentModule, jVar, jVar2);
    }

    public static WaitTimeUseCases provideWaitTimeUseCases(WaitTimeFragmentModule waitTimeFragmentModule, AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase, GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase) {
        return (WaitTimeUseCases) i.e(waitTimeFragmentModule.provideWaitTimeUseCases(allowToJoinTheWalkUpListUseCase, getWalkUpWaitTimeTextUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimeUseCases m258get() {
        return provideWaitTimeUseCases(this.module, (AllowToJoinTheWalkUpListUseCase) this.allowToJoinTheWalkUpListUseCaseProvider.get(), (GetWalkUpWaitTimeTextUseCase) this.getWalkUpWaitTimeTextUseCaseProvider.get());
    }
}
