package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCase;
import com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCaseImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpUiDataRepositoriesModule_BindCheckEligibilityAndPassesUseCaseFactory implements e<MmdpCheckEligibilityAndPassesUseCase> {
    private final j<MmdpCheckEligibilityAndPassesUseCaseImpl> checkEligibilityAndPassesUseCaseImplProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_BindCheckEligibilityAndPassesUseCaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpCheckEligibilityAndPassesUseCaseImpl> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.checkEligibilityAndPassesUseCaseImplProvider = jVar;
    }

    public static MmdpCheckEligibilityAndPassesUseCase bindCheckEligibilityAndPassesUseCase(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpCheckEligibilityAndPassesUseCaseImpl mmdpCheckEligibilityAndPassesUseCaseImpl) {
        return (MmdpCheckEligibilityAndPassesUseCase) i.e(mmdpUiDataRepositoriesModule.bindCheckEligibilityAndPassesUseCase(mmdpCheckEligibilityAndPassesUseCaseImpl));
    }

    public static MmdpUiDataRepositoriesModule_BindCheckEligibilityAndPassesUseCaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpCheckEligibilityAndPassesUseCaseImpl> jVar) {
        return new MmdpUiDataRepositoriesModule_BindCheckEligibilityAndPassesUseCaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpCheckEligibilityAndPassesUseCase m101get() {
        return bindCheckEligibilityAndPassesUseCase(this.module, (MmdpCheckEligibilityAndPassesUseCaseImpl) this.checkEligibilityAndPassesUseCaseImplProvider.get());
    }
}
