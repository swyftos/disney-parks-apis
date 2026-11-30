package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDiningArrivalTimeWindowDelegateAdapter_Factory implements e<MobileOrderDiningArrivalTimeWindowDelegateAdapter> {
    private final j<StickyEventBus> eventBusProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;

    private MobileOrderDiningArrivalTimeWindowDelegateAdapter_Factory(j<StickyEventBus> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.eventBusProvider = jVar;
        this.mobileOrderCopyProvider = jVar2;
    }

    public static MobileOrderDiningArrivalTimeWindowDelegateAdapter_Factory create(j<StickyEventBus> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new MobileOrderDiningArrivalTimeWindowDelegateAdapter_Factory(jVar, jVar2);
    }

    public static MobileOrderDiningArrivalTimeWindowDelegateAdapter newInstance(StickyEventBus stickyEventBus, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderDiningArrivalTimeWindowDelegateAdapter(stickyEventBus, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDiningArrivalTimeWindowDelegateAdapter m312get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get());
    }
}
