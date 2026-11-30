package com.disney.wdpro.sag.store_list_uplift.di;

import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftModule_MobileCheckoutStoreListEventRecorderFactory implements e<MobileCheckoutStoreListEventRecorder> {
    private final j<MobileCheckoutStoreListEventRecorderImpl> implProvider;
    private final StoreListUpliftModule module;

    private StoreListUpliftModule_MobileCheckoutStoreListEventRecorderFactory(StoreListUpliftModule storeListUpliftModule, j<MobileCheckoutStoreListEventRecorderImpl> jVar) {
        this.module = storeListUpliftModule;
        this.implProvider = jVar;
    }

    public static StoreListUpliftModule_MobileCheckoutStoreListEventRecorderFactory create(StoreListUpliftModule storeListUpliftModule, j<MobileCheckoutStoreListEventRecorderImpl> jVar) {
        return new StoreListUpliftModule_MobileCheckoutStoreListEventRecorderFactory(storeListUpliftModule, jVar);
    }

    public static MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder(StoreListUpliftModule storeListUpliftModule, MobileCheckoutStoreListEventRecorderImpl mobileCheckoutStoreListEventRecorderImpl) {
        return (MobileCheckoutStoreListEventRecorder) i.e(storeListUpliftModule.mobileCheckoutStoreListEventRecorder(mobileCheckoutStoreListEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutStoreListEventRecorder m292get() {
        return mobileCheckoutStoreListEventRecorder(this.module, (MobileCheckoutStoreListEventRecorderImpl) this.implProvider.get());
    }
}
