package com.disney.hkdlprofile.domain;

import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdlprofile/domain/HKDLUseCaseManager;", "", "webLoginUseCase", "Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "translationUseCase", "Lcom/disney/hkdlprofile/domain/TranslationUseCase;", "profileUseCase", "Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "<init>", "(Lcom/disney/hkdlprofile/domain/WebLoginUseCase;Lcom/disney/hkdlprofile/domain/TranslationUseCase;Lcom/disney/hkdlprofile/domain/ProfileUseCase;)V", "getWebLoginUseCase", "()Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "getTranslationUseCase", "()Lcom/disney/hkdlprofile/domain/TranslationUseCase;", "getProfileUseCase", "()Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HKDLUseCaseManager {
    private final ProfileUseCase profileUseCase;
    private final TranslationUseCase translationUseCase;
    private final WebLoginUseCase webLoginUseCase;

    @Inject
    public HKDLUseCaseManager(WebLoginUseCase webLoginUseCase, TranslationUseCase translationUseCase, ProfileUseCase profileUseCase) {
        Intrinsics.checkNotNullParameter(webLoginUseCase, "webLoginUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        Intrinsics.checkNotNullParameter(profileUseCase, "profileUseCase");
        this.webLoginUseCase = webLoginUseCase;
        this.translationUseCase = translationUseCase;
        this.profileUseCase = profileUseCase;
    }

    public final ProfileUseCase getProfileUseCase() {
        return this.profileUseCase;
    }

    public final TranslationUseCase getTranslationUseCase() {
        return this.translationUseCase;
    }

    public final WebLoginUseCase getWebLoginUseCase() {
        return this.webLoginUseCase;
    }
}
