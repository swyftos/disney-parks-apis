package com.disney.wdpro.opp.dine.atw.order_limit_reached;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ArrivalWindowOrderLimitReachedPresenterImpl_Factory implements e<ArrivalWindowOrderLimitReachedPresenterImpl> {
    private final j<StickyEventBus> eventBusProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;

    private ArrivalWindowOrderLimitReachedPresenterImpl_Factory(j<StickyEventBus> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.eventBusProvider = jVar;
        this.mobileOrderCopyProvider = jVar2;
    }

    public static ArrivalWindowOrderLimitReachedPresenterImpl_Factory create(j<StickyEventBus> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new ArrivalWindowOrderLimitReachedPresenterImpl_Factory(jVar, jVar2);
    }

    public static ArrivalWindowOrderLimitReachedPresenterImpl newInstance(StickyEventBus stickyEventBus, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new ArrivalWindowOrderLimitReachedPresenterImpl(stickyEventBus, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowOrderLimitReachedPresenterImpl m991get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get());
    }
}
