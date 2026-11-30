package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.UserApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ProfileRemoteDataSourceImpl_Factory implements e<ProfileRemoteDataSourceImpl> {
    private final j<AuthenticationManager> authenticatorManagerProvider;
    private final j<Executor> executorProvider;
    private final j<UserApiClient> userApiClientProvider;

    private ProfileRemoteDataSourceImpl_Factory(j<UserApiClient> jVar, j<AuthenticationManager> jVar2, j<Executor> jVar3) {
        this.userApiClientProvider = jVar;
        this.authenticatorManagerProvider = jVar2;
        this.executorProvider = jVar3;
    }

    public static ProfileRemoteDataSourceImpl_Factory create(j<UserApiClient> jVar, j<AuthenticationManager> jVar2, j<Executor> jVar3) {
        return new ProfileRemoteDataSourceImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ProfileRemoteDataSourceImpl newInstance(UserApiClient userApiClient, AuthenticationManager authenticationManager, Executor executor) {
        return new ProfileRemoteDataSourceImpl(userApiClient, authenticationManager, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileRemoteDataSourceImpl m63get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (AuthenticationManager) this.authenticatorManagerProvider.get(), (Executor) this.executorProvider.get());
    }
}
