package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes15.dex */
public final class RestaurantClosedErrorPresenterImpl_Factory implements jm0.e<RestaurantClosedErrorPresenterImpl> {
    private final jm0.j<MobileOrderCopyProvider> copyProvider;
    private final jm0.j<StickyEventBus> eventBusProvider;

    private RestaurantClosedErrorPresenterImpl_Factory(jm0.j<StickyEventBus> jVar, jm0.j<MobileOrderCopyProvider> jVar2) {
        this.eventBusProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static RestaurantClosedErrorPresenterImpl_Factory create(jm0.j<StickyEventBus> jVar, jm0.j<MobileOrderCopyProvider> jVar2) {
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
