package com.disney.wdpro.sag.store_list_uplift.di;

import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClientImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class StoreListUpliftModule_ProvideStoreListUpliftApiClientFactory implements e<StoreListUpliftApiClient> {
    private final j<StoreListUpliftApiClientImpl> implProvider;
    private final StoreListUpliftModule module;

    private StoreListUpliftModule_ProvideStoreListUpliftApiClientFactory(StoreListUpliftModule storeListUpliftModule, j<StoreListUpliftApiClientImpl> jVar) {
        this.module = storeListUpliftModule;
        this.implProvider = jVar;
    }

    public static StoreListUpliftModule_ProvideStoreListUpliftApiClientFactory create(StoreListUpliftModule storeListUpliftModule, j<StoreListUpliftApiClientImpl> jVar) {
        return new StoreListUpliftModule_ProvideStoreListUpliftApiClientFactory(storeListUpliftModule, jVar);
    }

    public static StoreListUpliftApiClient provideStoreListUpliftApiClient(StoreListUpliftModule storeListUpliftModule, StoreListUpliftApiClientImpl storeListUpliftApiClientImpl) {
        return (StoreListUpliftApiClient) i.e(storeListUpliftModule.provideStoreListUpliftApiClient(storeListUpliftApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListUpliftApiClient m198get() {
        return provideStoreListUpliftApiClient(this.module, (StoreListUpliftApiClientImpl) this.implProvider.get());
    }
}
