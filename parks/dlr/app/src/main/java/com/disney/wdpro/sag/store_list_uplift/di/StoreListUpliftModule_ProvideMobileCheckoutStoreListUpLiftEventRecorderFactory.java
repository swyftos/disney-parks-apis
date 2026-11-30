package com.disney.wdpro.sag.store_list_uplift.di;

import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftModule_ProvideMobileCheckoutStoreListUpLiftEventRecorderFactory implements e<MobileCheckoutStoreListUpLiftEventRecorder> {
    private final j<MobileCheckoutStoreListUpLiftEventRecorderImpl> implProvider;
    private final StoreListUpliftModule module;

    private StoreListUpliftModule_ProvideMobileCheckoutStoreListUpLiftEventRecorderFactory(StoreListUpliftModule storeListUpliftModule, j<MobileCheckoutStoreListUpLiftEventRecorderImpl> jVar) {
        this.module = storeListUpliftModule;
        this.implProvider = jVar;
    }

    public static StoreListUpliftModule_ProvideMobileCheckoutStoreListUpLiftEventRecorderFactory create(StoreListUpliftModule storeListUpliftModule, j<MobileCheckoutStoreListUpLiftEventRecorderImpl> jVar) {
        return new StoreListUpliftModule_ProvideMobileCheckoutStoreListUpLiftEventRecorderFactory(storeListUpliftModule, jVar);
    }

    public static MobileCheckoutStoreListUpLiftEventRecorder provideMobileCheckoutStoreListUpLiftEventRecorder(StoreListUpliftModule storeListUpliftModule, MobileCheckoutStoreListUpLiftEventRecorderImpl mobileCheckoutStoreListUpLiftEventRecorderImpl) {
        return (MobileCheckoutStoreListUpLiftEventRecorder) i.e(storeListUpliftModule.provideMobileCheckoutStoreListUpLiftEventRecorder(mobileCheckoutStoreListUpLiftEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutStoreListUpLiftEventRecorder m294get() {
        return provideMobileCheckoutStoreListUpLiftEventRecorder(this.module, (MobileCheckoutStoreListUpLiftEventRecorderImpl) this.implProvider.get());
    }
}
