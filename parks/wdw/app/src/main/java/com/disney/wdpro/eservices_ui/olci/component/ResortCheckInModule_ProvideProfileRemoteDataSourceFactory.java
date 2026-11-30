package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSource;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.UserApiClient;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvideProfileRemoteDataSourceFactory implements e<ProfileRemoteDataSource> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Executor> executorsProvider;
    private final ResortCheckInModule module;
    private final j<UserApiClient> userApiClientProvider;

    private ResortCheckInModule_ProvideProfileRemoteDataSourceFactory(ResortCheckInModule resortCheckInModule, j<UserApiClient> jVar, j<AuthenticationManager> jVar2, j<Executor> jVar3) {
        this.module = resortCheckInModule;
        this.userApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.executorsProvider = jVar3;
    }

    public static ResortCheckInModule_ProvideProfileRemoteDataSourceFactory create(ResortCheckInModule resortCheckInModule, j<UserApiClient> jVar, j<AuthenticationManager> jVar2, j<Executor> jVar3) {
        return new ResortCheckInModule_ProvideProfileRemoteDataSourceFactory(resortCheckInModule, jVar, jVar2, jVar3);
    }

    public static ProfileRemoteDataSource provideProfileRemoteDataSource(ResortCheckInModule resortCheckInModule, UserApiClient userApiClient, AuthenticationManager authenticationManager, Executor executor) {
        return (ProfileRemoteDataSource) i.e(resortCheckInModule.provideProfileRemoteDataSource(userApiClient, authenticationManager, executor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileRemoteDataSource m25get() {
        return provideProfileRemoteDataSource(this.module, (UserApiClient) this.userApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (Executor) this.executorsProvider.get());
    }
}
