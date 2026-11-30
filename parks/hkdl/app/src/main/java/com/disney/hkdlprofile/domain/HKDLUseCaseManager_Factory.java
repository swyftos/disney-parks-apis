package com.disney.hkdlprofile.domain;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLUseCaseManager_Factory implements e<HKDLUseCaseManager> {
    private final j<ProfileUseCase> profileUseCaseProvider;
    private final j<TranslationUseCase> translationUseCaseProvider;
    private final j<WebLoginUseCase> webLoginUseCaseProvider;

    private HKDLUseCaseManager_Factory(j<WebLoginUseCase> jVar, j<TranslationUseCase> jVar2, j<ProfileUseCase> jVar3) {
        this.webLoginUseCaseProvider = jVar;
        this.translationUseCaseProvider = jVar2;
        this.profileUseCaseProvider = jVar3;
    }

    public static HKDLUseCaseManager_Factory create(j<WebLoginUseCase> jVar, j<TranslationUseCase> jVar2, j<ProfileUseCase> jVar3) {
        return new HKDLUseCaseManager_Factory(jVar, jVar2, jVar3);
    }

    public static HKDLUseCaseManager newInstance(WebLoginUseCase webLoginUseCase, TranslationUseCase translationUseCase, ProfileUseCase profileUseCase) {
        return new HKDLUseCaseManager(webLoginUseCase, translationUseCase, profileUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLUseCaseManager m38get() {
        return newInstance((WebLoginUseCase) this.webLoginUseCaseProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get(), (ProfileUseCase) this.profileUseCaseProvider.get());
    }
}
