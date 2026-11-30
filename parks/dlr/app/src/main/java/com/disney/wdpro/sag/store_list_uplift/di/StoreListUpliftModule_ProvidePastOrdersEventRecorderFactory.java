package com.disney.wdpro.sag.store_list_uplift.di;

import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftModule_ProvidePastOrdersEventRecorderFactory implements e<MobileCheckoutPastOrdersEventRecorder> {
    private final j<MobileCheckoutPastOrdersEventRecorderImpl> implProvider;
    private final StoreListUpliftModule module;

    private StoreListUpliftModule_ProvidePastOrdersEventRecorderFactory(StoreListUpliftModule storeListUpliftModule, j<MobileCheckoutPastOrdersEventRecorderImpl> jVar) {
        this.module = storeListUpliftModule;
        this.implProvider = jVar;
    }

    public static StoreListUpliftModule_ProvidePastOrdersEventRecorderFactory create(StoreListUpliftModule storeListUpliftModule, j<MobileCheckoutPastOrdersEventRecorderImpl> jVar) {
        return new StoreListUpliftModule_ProvidePastOrdersEventRecorderFactory(storeListUpliftModule, jVar);
    }

    public static MobileCheckoutPastOrdersEventRecorder providePastOrdersEventRecorder(StoreListUpliftModule storeListUpliftModule, MobileCheckoutPastOrdersEventRecorderImpl mobileCheckoutPastOrdersEventRecorderImpl) {
        return (MobileCheckoutPastOrdersEventRecorder) i.e(storeListUpliftModule.providePastOrdersEventRecorder(mobileCheckoutPastOrdersEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPastOrdersEventRecorder m296get() {
        return providePastOrdersEventRecorder(this.module, (MobileCheckoutPastOrdersEventRecorderImpl) this.implProvider.get());
    }
}
