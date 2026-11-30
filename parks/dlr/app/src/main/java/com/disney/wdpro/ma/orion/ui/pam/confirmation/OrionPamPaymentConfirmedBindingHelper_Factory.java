package com.disney.wdpro.ma.orion.ui.pam.confirmation;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedBindingHelper_Factory implements tk0.e<OrionPamPaymentConfirmedBindingHelper> {
    private final j<OrionDestination> orionDestinationProvider;

    private OrionPamPaymentConfirmedBindingHelper_Factory(j<OrionDestination> jVar) {
        this.orionDestinationProvider = jVar;
    }

    public static OrionPamPaymentConfirmedBindingHelper_Factory create(j<OrionDestination> jVar) {
        return new OrionPamPaymentConfirmedBindingHelper_Factory(jVar);
    }

    public static OrionPamPaymentConfirmedBindingHelper newInstance(OrionDestination orionDestination) {
        return new OrionPamPaymentConfirmedBindingHelper(orionDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentConfirmedBindingHelper m521get() {
        return newInstance((OrionDestination) this.orionDestinationProvider.get());
    }
}
