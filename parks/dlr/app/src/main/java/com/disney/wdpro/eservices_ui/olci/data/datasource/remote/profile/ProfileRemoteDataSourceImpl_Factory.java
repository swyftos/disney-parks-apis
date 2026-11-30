package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ProfileRemoteDataSourceImpl_Factory implements e<ProfileRemoteDataSourceImpl> {
    private final j<f> authenticatorManagerProvider;
    private final j<Executor> executorProvider;
    private final j<UserApiClient> userApiClientProvider;

    private ProfileRemoteDataSourceImpl_Factory(j<UserApiClient> jVar, j<f> jVar2, j<Executor> jVar3) {
        this.userApiClientProvider = jVar;
        this.authenticatorManagerProvider = jVar2;
        this.executorProvider = jVar3;
    }

    public static ProfileRemoteDataSourceImpl_Factory create(j<UserApiClient> jVar, j<f> jVar2, j<Executor> jVar3) {
        return new ProfileRemoteDataSourceImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ProfileRemoteDataSourceImpl newInstance(UserApiClient userApiClient, f fVar, Executor executor) {
        return new ProfileRemoteDataSourceImpl(userApiClient, fVar, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileRemoteDataSourceImpl m161get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (f) this.authenticatorManagerProvider.get(), (Executor) this.executorProvider.get());
    }
}
