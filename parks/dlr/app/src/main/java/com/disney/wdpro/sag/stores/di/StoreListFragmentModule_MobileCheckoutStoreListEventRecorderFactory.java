package com.disney.wdpro.sag.stores.di;

import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListFragmentModule_MobileCheckoutStoreListEventRecorderFactory implements e<MobileCheckoutStoreListEventRecorder> {
    private final j<MobileCheckoutStoreListEventRecorderImpl> implProvider;
    private final StoreListFragmentModule module;

    private StoreListFragmentModule_MobileCheckoutStoreListEventRecorderFactory(StoreListFragmentModule storeListFragmentModule, j<MobileCheckoutStoreListEventRecorderImpl> jVar) {
        this.module = storeListFragmentModule;
        this.implProvider = jVar;
    }

    public static StoreListFragmentModule_MobileCheckoutStoreListEventRecorderFactory create(StoreListFragmentModule storeListFragmentModule, j<MobileCheckoutStoreListEventRecorderImpl> jVar) {
        return new StoreListFragmentModule_MobileCheckoutStoreListEventRecorderFactory(storeListFragmentModule, jVar);
    }

    public static MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder(StoreListFragmentModule storeListFragmentModule, MobileCheckoutStoreListEventRecorderImpl mobileCheckoutStoreListEventRecorderImpl) {
        return (MobileCheckoutStoreListEventRecorder) i.e(storeListFragmentModule.mobileCheckoutStoreListEventRecorder(mobileCheckoutStoreListEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutStoreListEventRecorder m316get() {
        return mobileCheckoutStoreListEventRecorder(this.module, (MobileCheckoutStoreListEventRecorderImpl) this.implProvider.get());
    }
}
