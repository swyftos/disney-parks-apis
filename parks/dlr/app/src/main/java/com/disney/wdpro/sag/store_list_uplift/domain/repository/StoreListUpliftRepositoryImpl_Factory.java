package com.disney.wdpro.sag.store_list_uplift.domain.repository;

import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftRepositoryImpl_Factory implements e<StoreListUpliftRepositoryImpl> {
    private final j<StoreListUpliftApiClient> apiClientProvider;
    private final j<ScanAndGoRepository> scanAndGoRepositoryProvider;

    private StoreListUpliftRepositoryImpl_Factory(j<StoreListUpliftApiClient> jVar, j<ScanAndGoRepository> jVar2) {
        this.apiClientProvider = jVar;
        this.scanAndGoRepositoryProvider = jVar2;
    }

    public static StoreListUpliftRepositoryImpl_Factory create(j<StoreListUpliftApiClient> jVar, j<ScanAndGoRepository> jVar2) {
        return new StoreListUpliftRepositoryImpl_Factory(jVar, jVar2);
    }

    public static StoreListUpliftRepositoryImpl newInstance(StoreListUpliftApiClient storeListUpliftApiClient, ScanAndGoRepository scanAndGoRepository) {
        return new StoreListUpliftRepositoryImpl(storeListUpliftApiClient, scanAndGoRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListUpliftRepositoryImpl m302get() {
        return newInstance((StoreListUpliftApiClient) this.apiClientProvider.get(), (ScanAndGoRepository) this.scanAndGoRepositoryProvider.get());
    }
}
