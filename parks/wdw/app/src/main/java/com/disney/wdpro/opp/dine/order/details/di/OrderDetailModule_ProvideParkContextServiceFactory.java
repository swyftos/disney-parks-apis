package com.disney.wdpro.opp.dine.order.details.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jm0.e;
import jm0.i;
import jm0.j;
import zp.c;

/* JADX INFO: loaded from: classes15.dex */
public final class OrderDetailModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final OrderDetailModule module;

    private OrderDetailModule_ProvideParkContextServiceFactory(OrderDetailModule orderDetailModule, j<ParkContextServiceImpl> jVar) {
        this.module = orderDetailModule;
        this.implProvider = jVar;
    }

    public static OrderDetailModule_ProvideParkContextServiceFactory create(OrderDetailModule orderDetailModule, j<ParkContextServiceImpl> jVar) {
        return new OrderDetailModule_ProvideParkContextServiceFactory(orderDetailModule, jVar);
    }

    public static c provideParkContextService(OrderDetailModule orderDetailModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(orderDetailModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
