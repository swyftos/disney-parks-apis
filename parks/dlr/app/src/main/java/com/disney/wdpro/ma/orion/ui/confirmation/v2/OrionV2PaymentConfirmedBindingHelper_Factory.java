package com.disney.wdpro.ma.orion.ui.confirmation.v2;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionV2PaymentConfirmedBindingHelper_Factory implements tk0.e<OrionV2PaymentConfirmedBindingHelper> {
    private final j<OrionDestination> orionDestinationProvider;

    private OrionV2PaymentConfirmedBindingHelper_Factory(j<OrionDestination> jVar) {
        this.orionDestinationProvider = jVar;
    }

    public static OrionV2PaymentConfirmedBindingHelper_Factory create(j<OrionDestination> jVar) {
        return new OrionV2PaymentConfirmedBindingHelper_Factory(jVar);
    }

    public static OrionV2PaymentConfirmedBindingHelper newInstance(OrionDestination orionDestination) {
        return new OrionV2PaymentConfirmedBindingHelper(orionDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionV2PaymentConfirmedBindingHelper m90get() {
        return newInstance((OrionDestination) this.orionDestinationProvider.get());
    }
}
