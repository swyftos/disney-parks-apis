package com.disney.hkdlprofile.data.repository;

import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlprofile.data.datasource.LocalLoginTokenDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteLoginTokenDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class LoginTokenRepository_Factory implements e<LoginTokenRepository> {
    private final j<AuthTokenGenerationRepository> authTokenGenerationRepositoryProvider;
    private final j<HKDLCommonResourceManager> commonResourceManagerProvider;
    private final j<LocalLoginTokenDataSource> localLoginTokenDataSourceProvider;
    private final j<RemoteLoginTokenDataSource> remoteLoginTokenDataSourceProvider;

    private LoginTokenRepository_Factory(j<RemoteLoginTokenDataSource> jVar, j<LocalLoginTokenDataSource> jVar2, j<AuthTokenGenerationRepository> jVar3, j<HKDLCommonResourceManager> jVar4) {
        this.remoteLoginTokenDataSourceProvider = jVar;
        this.localLoginTokenDataSourceProvider = jVar2;
        this.authTokenGenerationRepositoryProvider = jVar3;
        this.commonResourceManagerProvider = jVar4;
    }

    public static LoginTokenRepository_Factory create(j<RemoteLoginTokenDataSource> jVar, j<LocalLoginTokenDataSource> jVar2, j<AuthTokenGenerationRepository> jVar3, j<HKDLCommonResourceManager> jVar4) {
        return new LoginTokenRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static LoginTokenRepository newInstance(RemoteLoginTokenDataSource remoteLoginTokenDataSource, LocalLoginTokenDataSource localLoginTokenDataSource, AuthTokenGenerationRepository authTokenGenerationRepository, HKDLCommonResourceManager hKDLCommonResourceManager) {
        return new LoginTokenRepository(remoteLoginTokenDataSource, localLoginTokenDataSource, authTokenGenerationRepository, hKDLCommonResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoginTokenRepository m14get() {
        return newInstance((RemoteLoginTokenDataSource) this.remoteLoginTokenDataSourceProvider.get(), (LocalLoginTokenDataSource) this.localLoginTokenDataSourceProvider.get(), (AuthTokenGenerationRepository) this.authTokenGenerationRepositoryProvider.get(), (HKDLCommonResourceManager) this.commonResourceManagerProvider.get());
    }
}
