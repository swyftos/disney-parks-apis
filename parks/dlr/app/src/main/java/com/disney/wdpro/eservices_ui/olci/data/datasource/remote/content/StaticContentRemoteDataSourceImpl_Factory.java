package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class StaticContentRemoteDataSourceImpl_Factory implements e<StaticContentRemoteDataSourceImpl> {
    private final j<CheckInStaticContentApiClient> checkInStaticContentApiClientProvider;
    private final j<Executor> executorProvider;

    private StaticContentRemoteDataSourceImpl_Factory(j<CheckInStaticContentApiClient> jVar, j<Executor> jVar2) {
        this.checkInStaticContentApiClientProvider = jVar;
        this.executorProvider = jVar2;
    }

    public static StaticContentRemoteDataSourceImpl_Factory create(j<CheckInStaticContentApiClient> jVar, j<Executor> jVar2) {
        return new StaticContentRemoteDataSourceImpl_Factory(jVar, jVar2);
    }

    public static StaticContentRemoteDataSourceImpl newInstance(CheckInStaticContentApiClient checkInStaticContentApiClient, Executor executor) {
        return new StaticContentRemoteDataSourceImpl(checkInStaticContentApiClient, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StaticContentRemoteDataSourceImpl m155get() {
        return newInstance((CheckInStaticContentApiClient) this.checkInStaticContentApiClientProvider.get(), (Executor) this.executorProvider.get());
    }
}
