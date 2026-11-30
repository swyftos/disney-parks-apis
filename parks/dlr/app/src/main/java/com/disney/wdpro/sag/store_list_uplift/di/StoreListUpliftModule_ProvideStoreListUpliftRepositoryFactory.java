package com.disney.wdpro.sag.store_list_uplift.di;

import com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepository;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.StoreListUpliftRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftModule_ProvideStoreListUpliftRepositoryFactory implements e<StoreListUpliftRepository> {
    private final j<StoreListUpliftRepositoryImpl> implProvider;
    private final StoreListUpliftModule module;

    private StoreListUpliftModule_ProvideStoreListUpliftRepositoryFactory(StoreListUpliftModule storeListUpliftModule, j<StoreListUpliftRepositoryImpl> jVar) {
        this.module = storeListUpliftModule;
        this.implProvider = jVar;
    }

    public static StoreListUpliftModule_ProvideStoreListUpliftRepositoryFactory create(StoreListUpliftModule storeListUpliftModule, j<StoreListUpliftRepositoryImpl> jVar) {
        return new StoreListUpliftModule_ProvideStoreListUpliftRepositoryFactory(storeListUpliftModule, jVar);
    }

    public static StoreListUpliftRepository provideStoreListUpliftRepository(StoreListUpliftModule storeListUpliftModule, StoreListUpliftRepositoryImpl storeListUpliftRepositoryImpl) {
        return (StoreListUpliftRepository) i.e(storeListUpliftModule.provideStoreListUpliftRepository(storeListUpliftRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListUpliftRepository m298get() {
        return provideStoreListUpliftRepository(this.module, (StoreListUpliftRepositoryImpl) this.implProvider.get());
    }
}
