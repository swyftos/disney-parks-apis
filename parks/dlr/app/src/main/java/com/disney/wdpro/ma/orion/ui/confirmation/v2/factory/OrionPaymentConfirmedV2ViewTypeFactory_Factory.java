package com.disney.wdpro.ma.orion.ui.confirmation.v2.factory;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedV2ViewTypeFactory_Factory implements e<OrionPaymentConfirmedV2ViewTypeFactory> {
    private final j<x> timeProvider;

    private OrionPaymentConfirmedV2ViewTypeFactory_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static OrionPaymentConfirmedV2ViewTypeFactory_Factory create(j<x> jVar) {
        return new OrionPaymentConfirmedV2ViewTypeFactory_Factory(jVar);
    }

    public static OrionPaymentConfirmedV2ViewTypeFactory newInstance(x xVar) {
        return new OrionPaymentConfirmedV2ViewTypeFactory(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmedV2ViewTypeFactory m103get() {
        return newInstance((x) this.timeProvider.get());
    }
}
