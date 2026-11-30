package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class RestaurantClosedErrorPresenterImpl_Factory implements tk0.e<RestaurantClosedErrorPresenterImpl> {
    private final tk0.j<MobileOrderCopyProvider> copyProvider;
    private final tk0.j<StickyEventBus> eventBusProvider;

    private RestaurantClosedErrorPresenterImpl_Factory(tk0.j<StickyEventBus> jVar, tk0.j<MobileOrderCopyProvider> jVar2) {
        this.eventBusProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static RestaurantClosedErrorPresenterImpl_Factory create(tk0.j<StickyEventBus> jVar, tk0.j<MobileOrderCopyProvider> jVar2) {
        return new RestaurantClosedErrorPresenterImpl_Factory(jVar, jVar2);
    }

    public static RestaurantClosedErrorPresenterImpl newInstance(StickyEventBus stickyEventBus, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new RestaurantClosedErrorPresenterImpl(stickyEventBus, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RestaurantClosedErrorPresenterImpl m373get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
