package com.disney.wdpro.opp.dine.data.services.util;

import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrderTotalApiRequestBodyBuilderImpl_Factory implements e<OrderTotalApiRequestBodyBuilderImpl> {
    private final j<MobileOrderOrchestrationEnvironment> environmentProvider;

    private OrderTotalApiRequestBodyBuilderImpl_Factory(j<MobileOrderOrchestrationEnvironment> jVar) {
        this.environmentProvider = jVar;
    }

    public static OrderTotalApiRequestBodyBuilderImpl_Factory create(j<MobileOrderOrchestrationEnvironment> jVar) {
        return new OrderTotalApiRequestBodyBuilderImpl_Factory(jVar);
    }

    public static OrderTotalApiRequestBodyBuilderImpl newInstance(MobileOrderOrchestrationEnvironment mobileOrderOrchestrationEnvironment) {
        return new OrderTotalApiRequestBodyBuilderImpl(mobileOrderOrchestrationEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderTotalApiRequestBodyBuilderImpl m1013get() {
        return newInstance((MobileOrderOrchestrationEnvironment) this.environmentProvider.get());
    }
}
