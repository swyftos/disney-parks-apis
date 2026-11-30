package com.disney.wdpro.sag.stores.di;

import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListFragmentModule_ProvidePastOrdersEventRecorderFactory implements e<MobileCheckoutPastOrdersEventRecorder> {
    private final j<MobileCheckoutPastOrdersEventRecorderImpl> implProvider;
    private final StoreListFragmentModule module;

    private StoreListFragmentModule_ProvidePastOrdersEventRecorderFactory(StoreListFragmentModule storeListFragmentModule, j<MobileCheckoutPastOrdersEventRecorderImpl> jVar) {
        this.module = storeListFragmentModule;
        this.implProvider = jVar;
    }

    public static StoreListFragmentModule_ProvidePastOrdersEventRecorderFactory create(StoreListFragmentModule storeListFragmentModule, j<MobileCheckoutPastOrdersEventRecorderImpl> jVar) {
        return new StoreListFragmentModule_ProvidePastOrdersEventRecorderFactory(storeListFragmentModule, jVar);
    }

    public static MobileCheckoutPastOrdersEventRecorder providePastOrdersEventRecorder(StoreListFragmentModule storeListFragmentModule, MobileCheckoutPastOrdersEventRecorderImpl mobileCheckoutPastOrdersEventRecorderImpl) {
        return (MobileCheckoutPastOrdersEventRecorder) i.e(storeListFragmentModule.providePastOrdersEventRecorder(mobileCheckoutPastOrdersEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPastOrdersEventRecorder m318get() {
        return providePastOrdersEventRecorder(this.module, (MobileCheckoutPastOrdersEventRecorderImpl) this.implProvider.get());
    }
}
