package com.disney.wdpro.sag.stores.di;

import com.disney.wdpro.sag.stores.factory.LocationAwareStoreListViewFactory;
import com.disney.wdpro.sag.stores.factory.StoreListViewFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class StoreListFragmentModule_ProvideStoreListViewFactoryFactory implements e<StoreListViewFactory> {
    private final StoreListFragmentModule module;
    private final j<LocationAwareStoreListViewFactory> simpleStoreListViewFactoryProvider;

    private StoreListFragmentModule_ProvideStoreListViewFactoryFactory(StoreListFragmentModule storeListFragmentModule, j<LocationAwareStoreListViewFactory> jVar) {
        this.module = storeListFragmentModule;
        this.simpleStoreListViewFactoryProvider = jVar;
    }

    public static StoreListFragmentModule_ProvideStoreListViewFactoryFactory create(StoreListFragmentModule storeListFragmentModule, j<LocationAwareStoreListViewFactory> jVar) {
        return new StoreListFragmentModule_ProvideStoreListViewFactoryFactory(storeListFragmentModule, jVar);
    }

    public static StoreListViewFactory provideStoreListViewFactory(StoreListFragmentModule storeListFragmentModule, LocationAwareStoreListViewFactory locationAwareStoreListViewFactory) {
        return (StoreListViewFactory) i.e(storeListFragmentModule.provideStoreListViewFactory(locationAwareStoreListViewFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListViewFactory m222get() {
        return provideStoreListViewFactory(this.module, (LocationAwareStoreListViewFactory) this.simpleStoreListViewFactoryProvider.get());
    }
}
