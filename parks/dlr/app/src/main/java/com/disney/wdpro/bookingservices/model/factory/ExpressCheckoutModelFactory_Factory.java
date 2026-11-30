package com.disney.wdpro.bookingservices.model.factory;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class ExpressCheckoutModelFactory_Factory implements e<ExpressCheckoutModelFactory> {
    private final j<x> timeProvider;

    private ExpressCheckoutModelFactory_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static ExpressCheckoutModelFactory_Factory create(j<x> jVar) {
        return new ExpressCheckoutModelFactory_Factory(jVar);
    }

    public static ExpressCheckoutModelFactory newInstance(x xVar) {
        return new ExpressCheckoutModelFactory(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExpressCheckoutModelFactory m5get() {
        return newInstance((x) this.timeProvider.get());
    }
}
