package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.data.repository.ProfileSessionRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.VoucherRepository;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class VoucherUseCase_Factory implements dl0.e<VoucherUseCase> {
    private final j<ProfileSessionRepository> profileSessionRepositoryProvider;
    private final j<TranslationUseCase> translationUseCaseProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;
    private final j<VoucherRepository> voucherRepositoryProvider;

    private VoucherUseCase_Factory(j<VoucherRepository> jVar, j<UiConfigUseCase> jVar2, j<TranslationUseCase> jVar3, j<ProfileSessionRepository> jVar4) {
        this.voucherRepositoryProvider = jVar;
        this.uiConfigUseCaseProvider = jVar2;
        this.translationUseCaseProvider = jVar3;
        this.profileSessionRepositoryProvider = jVar4;
    }

    public static VoucherUseCase_Factory create(j<VoucherRepository> jVar, j<UiConfigUseCase> jVar2, j<TranslationUseCase> jVar3, j<ProfileSessionRepository> jVar4) {
        return new VoucherUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static VoucherUseCase newInstance(VoucherRepository voucherRepository, UiConfigUseCase uiConfigUseCase, TranslationUseCase translationUseCase, ProfileSessionRepository profileSessionRepository) {
        return new VoucherUseCase(voucherRepository, uiConfigUseCase, translationUseCase, profileSessionRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VoucherUseCase m123get() {
        return newInstance((VoucherRepository) this.voucherRepositoryProvider.get(), (UiConfigUseCase) this.uiConfigUseCaseProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get(), (ProfileSessionRepository) this.profileSessionRepositoryProvider.get());
    }
}
