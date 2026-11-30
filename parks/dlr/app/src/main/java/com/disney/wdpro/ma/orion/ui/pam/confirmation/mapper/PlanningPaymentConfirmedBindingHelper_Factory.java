package com.disney.wdpro.ma.orion.ui.pam.confirmation.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PlanningPaymentConfirmedBindingHelper_Factory implements e<PlanningPaymentConfirmedBindingHelper> {
    private final j<OrionDestination> orionDestinationProvider;
    private final j<x> timeProvider;

    private PlanningPaymentConfirmedBindingHelper_Factory(j<OrionDestination> jVar, j<x> jVar2) {
        this.orionDestinationProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static PlanningPaymentConfirmedBindingHelper_Factory create(j<OrionDestination> jVar, j<x> jVar2) {
        return new PlanningPaymentConfirmedBindingHelper_Factory(jVar, jVar2);
    }

    public static PlanningPaymentConfirmedBindingHelper newInstance(OrionDestination orionDestination, x xVar) {
        return new PlanningPaymentConfirmedBindingHelper(orionDestination, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningPaymentConfirmedBindingHelper m548get() {
        return newInstance((OrionDestination) this.orionDestinationProvider.get(), (x) this.timeProvider.get());
    }
}
