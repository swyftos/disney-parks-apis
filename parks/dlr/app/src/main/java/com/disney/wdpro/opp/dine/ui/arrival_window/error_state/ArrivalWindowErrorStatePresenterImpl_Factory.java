package com.disney.wdpro.opp.dine.ui.arrival_window.error_state;

import com.disney.wdpro.opp.dine.restaurant.list.activity.ArrivalWindowErrorStateSession;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class ArrivalWindowErrorStatePresenterImpl_Factory implements e<ArrivalWindowErrorStatePresenterImpl> {
    private final j<ArrivalWindowErrorStateSession> arrivalWindowErrorStateSessionProvider;
    private final j<StickyEventBus> eventBusProvider;

    private ArrivalWindowErrorStatePresenterImpl_Factory(j<StickyEventBus> jVar, j<ArrivalWindowErrorStateSession> jVar2) {
        this.eventBusProvider = jVar;
        this.arrivalWindowErrorStateSessionProvider = jVar2;
    }

    public static ArrivalWindowErrorStatePresenterImpl_Factory create(j<StickyEventBus> jVar, j<ArrivalWindowErrorStateSession> jVar2) {
        return new ArrivalWindowErrorStatePresenterImpl_Factory(jVar, jVar2);
    }

    public static ArrivalWindowErrorStatePresenterImpl newInstance(StickyEventBus stickyEventBus, ArrivalWindowErrorStateSession arrivalWindowErrorStateSession) {
        return new ArrivalWindowErrorStatePresenterImpl(stickyEventBus, arrivalWindowErrorStateSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowErrorStatePresenterImpl m26get() {
        return newInstance((StickyEventBus) this.eventBusProvider.get(), (ArrivalWindowErrorStateSession) this.arrivalWindowErrorStateSessionProvider.get());
    }
}
