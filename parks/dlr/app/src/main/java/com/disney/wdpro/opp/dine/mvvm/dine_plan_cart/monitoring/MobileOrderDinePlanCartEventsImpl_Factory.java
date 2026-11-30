package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring;

import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartEventsImpl_Factory implements e<MobileOrderDinePlanCartEventsImpl> {
    private final j<MobileOrderCartEventRecorder> eventRecorderProvider;
    private final j<MobileOrderDinePlanCartRepository> repositoryProvider;

    private MobileOrderDinePlanCartEventsImpl_Factory(j<MobileOrderCartEventRecorder> jVar, j<MobileOrderDinePlanCartRepository> jVar2) {
        this.eventRecorderProvider = jVar;
        this.repositoryProvider = jVar2;
    }

    public static MobileOrderDinePlanCartEventsImpl_Factory create(j<MobileOrderCartEventRecorder> jVar, j<MobileOrderDinePlanCartRepository> jVar2) {
        return new MobileOrderDinePlanCartEventsImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderDinePlanCartEventsImpl newInstance(MobileOrderCartEventRecorder mobileOrderCartEventRecorder, MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        return new MobileOrderDinePlanCartEventsImpl(mobileOrderCartEventRecorder, mobileOrderDinePlanCartRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartEventsImpl m111get() {
        return newInstance((MobileOrderCartEventRecorder) this.eventRecorderProvider.get(), (MobileOrderDinePlanCartRepository) this.repositoryProvider.get());
    }
}
