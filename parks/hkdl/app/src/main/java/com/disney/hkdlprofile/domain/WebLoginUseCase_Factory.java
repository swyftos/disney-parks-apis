package com.disney.hkdlprofile.domain;

import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlprofile.data.repository.AuthTokenGenerationRepository;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class WebLoginUseCase_Factory implements e<WebLoginUseCase> {
    private final j<AuthTokenGenerationRepository> authTokenGenerationRepositoryProvider;
    private final j<HKDLCommonResourceManager> commonResourceManagerProvider;
    private final j<LoginTokenRepository> loginTokenRepositoryProvider;
    private final j<ProfileUseCase> profileUseCaseProvider;

    private WebLoginUseCase_Factory(j<HKDLCommonResourceManager> jVar, j<LoginTokenRepository> jVar2, j<ProfileUseCase> jVar3, j<AuthTokenGenerationRepository> jVar4) {
        this.commonResourceManagerProvider = jVar;
        this.loginTokenRepositoryProvider = jVar2;
        this.profileUseCaseProvider = jVar3;
        this.authTokenGenerationRepositoryProvider = jVar4;
    }

    public static WebLoginUseCase_Factory create(j<HKDLCommonResourceManager> jVar, j<LoginTokenRepository> jVar2, j<ProfileUseCase> jVar3, j<AuthTokenGenerationRepository> jVar4) {
        return new WebLoginUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static WebLoginUseCase newInstance(HKDLCommonResourceManager hKDLCommonResourceManager, LoginTokenRepository loginTokenRepository, ProfileUseCase profileUseCase, AuthTokenGenerationRepository authTokenGenerationRepository) {
        return new WebLoginUseCase(hKDLCommonResourceManager, loginTokenRepository, profileUseCase, authTokenGenerationRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WebLoginUseCase m42get() {
        return newInstance((HKDLCommonResourceManager) this.commonResourceManagerProvider.get(), (LoginTokenRepository) this.loginTokenRepositoryProvider.get(), (ProfileUseCase) this.profileUseCaseProvider.get(), (AuthTokenGenerationRepository) this.authTokenGenerationRepositoryProvider.get());
    }
}
