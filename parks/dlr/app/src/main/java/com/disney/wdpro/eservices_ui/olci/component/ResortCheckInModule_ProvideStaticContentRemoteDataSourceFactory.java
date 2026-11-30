package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideStaticContentRemoteDataSourceFactory implements e<StaticContentRemoteDataSource> {
    private final j<CheckInStaticContentApiClient> checkInStaticContentApiClientProvider;
    private final j<Executor> executorsProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideStaticContentRemoteDataSourceFactory(ResortCheckInModule resortCheckInModule, j<CheckInStaticContentApiClient> jVar, j<Executor> jVar2) {
        this.module = resortCheckInModule;
        this.checkInStaticContentApiClientProvider = jVar;
        this.executorsProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideStaticContentRemoteDataSourceFactory create(ResortCheckInModule resortCheckInModule, j<CheckInStaticContentApiClient> jVar, j<Executor> jVar2) {
        return new ResortCheckInModule_ProvideStaticContentRemoteDataSourceFactory(resortCheckInModule, jVar, jVar2);
    }

    public static StaticContentRemoteDataSource provideStaticContentRemoteDataSource(ResortCheckInModule resortCheckInModule, CheckInStaticContentApiClient checkInStaticContentApiClient, Executor executor) {
        return (StaticContentRemoteDataSource) i.e(resortCheckInModule.provideStaticContentRemoteDataSource(checkInStaticContentApiClient, executor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StaticContentRemoteDataSource m132get() {
        return provideStaticContentRemoteDataSource(this.module, (CheckInStaticContentApiClient) this.checkInStaticContentApiClientProvider.get(), (Executor) this.executorsProvider.get());
    }
}
