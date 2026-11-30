package com.disney.wdpro.bookingservices.model.factory;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class CreateOrderModelFactory_Factory implements e<CreateOrderModelFactory> {
    private final j<x> timeProvider;

    private CreateOrderModelFactory_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static CreateOrderModelFactory_Factory create(j<x> jVar) {
        return new CreateOrderModelFactory_Factory(jVar);
    }

    public static CreateOrderModelFactory newInstance(x xVar) {
        return new CreateOrderModelFactory(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreateOrderModelFactory m4get() {
        return newInstance((x) this.timeProvider.get());
    }
}
