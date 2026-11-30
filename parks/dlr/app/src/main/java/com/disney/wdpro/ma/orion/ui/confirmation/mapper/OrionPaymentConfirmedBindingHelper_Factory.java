package com.disney.wdpro.ma.orion.ui.confirmation.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedBindingHelper_Factory implements e<OrionPaymentConfirmedBindingHelper> {
    private final j<OrionDestination> orionDestinationProvider;
    private final j<x> timeProvider;

    private OrionPaymentConfirmedBindingHelper_Factory(j<OrionDestination> jVar, j<x> jVar2) {
        this.orionDestinationProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static OrionPaymentConfirmedBindingHelper_Factory create(j<OrionDestination> jVar, j<x> jVar2) {
        return new OrionPaymentConfirmedBindingHelper_Factory(jVar, jVar2);
    }

    public static OrionPaymentConfirmedBindingHelper newInstance(OrionDestination orionDestination, x xVar) {
        return new OrionPaymentConfirmedBindingHelper(orionDestination, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmedBindingHelper m85get() {
        return newInstance((OrionDestination) this.orionDestinationProvider.get(), (x) this.timeProvider.get());
    }
}
