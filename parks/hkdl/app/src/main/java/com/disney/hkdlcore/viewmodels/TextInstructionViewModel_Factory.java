package com.disney.hkdlcore.viewmodels;

import com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class TextInstructionViewModel_Factory implements dl0.e<TextInstructionViewModel> {
    private final dl0.j<StandardRemoteAssetsUseCase> standardRemoteAssetsUseCaseProvider;

    private TextInstructionViewModel_Factory(dl0.j<StandardRemoteAssetsUseCase> jVar) {
        this.standardRemoteAssetsUseCaseProvider = jVar;
    }

    public static TextInstructionViewModel_Factory create(dl0.j<StandardRemoteAssetsUseCase> jVar) {
        return new TextInstructionViewModel_Factory(jVar);
    }

    public static TextInstructionViewModel newInstance(StandardRemoteAssetsUseCase standardRemoteAssetsUseCase) {
        return new TextInstructionViewModel(standardRemoteAssetsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TextInstructionViewModel m335get() {
        return newInstance((StandardRemoteAssetsUseCase) this.standardRemoteAssetsUseCaseProvider.get());
    }
}
