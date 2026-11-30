package com.disney.hkdlprofile.data.repository;

import com.disney.hkdlprofile.data.datasource.RemoteAuthTokenJWTDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteAuthTokenUrlDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class AuthTokenGenerationRepository_Factory implements e<AuthTokenGenerationRepository> {
    private final j<RemoteAuthTokenJWTDataSource> remoteAuthTokenJWTDataSourceProvider;
    private final j<RemoteAuthTokenUrlDataSource> remoteAuthTokenUrlDataSourceProvider;

    private AuthTokenGenerationRepository_Factory(j<RemoteAuthTokenUrlDataSource> jVar, j<RemoteAuthTokenJWTDataSource> jVar2) {
        this.remoteAuthTokenUrlDataSourceProvider = jVar;
        this.remoteAuthTokenJWTDataSourceProvider = jVar2;
    }

    public static AuthTokenGenerationRepository_Factory create(j<RemoteAuthTokenUrlDataSource> jVar, j<RemoteAuthTokenJWTDataSource> jVar2) {
        return new AuthTokenGenerationRepository_Factory(jVar, jVar2);
    }

    public static AuthTokenGenerationRepository newInstance(RemoteAuthTokenUrlDataSource remoteAuthTokenUrlDataSource, RemoteAuthTokenJWTDataSource remoteAuthTokenJWTDataSource) {
        return new AuthTokenGenerationRepository(remoteAuthTokenUrlDataSource, remoteAuthTokenJWTDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthTokenGenerationRepository m13get() {
        return newInstance((RemoteAuthTokenUrlDataSource) this.remoteAuthTokenUrlDataSourceProvider.get(), (RemoteAuthTokenJWTDataSource) this.remoteAuthTokenJWTDataSourceProvider.get());
    }
}
