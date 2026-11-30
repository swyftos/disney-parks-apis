package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ArrivalWindowManagerImpl_Factory implements e<ArrivalWindowManagerImpl> {
    private final j<ArrivalWindowServiceApiClient> arrivalWindowServiceApiClientProvider;

    private ArrivalWindowManagerImpl_Factory(j<ArrivalWindowServiceApiClient> jVar) {
        this.arrivalWindowServiceApiClientProvider = jVar;
    }

    public static ArrivalWindowManagerImpl_Factory create(j<ArrivalWindowServiceApiClient> jVar) {
        return new ArrivalWindowManagerImpl_Factory(jVar);
    }

    public static ArrivalWindowManagerImpl newInstance(ArrivalWindowServiceApiClient arrivalWindowServiceApiClient) {
        return new ArrivalWindowManagerImpl(arrivalWindowServiceApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowManagerImpl m421get() {
        return newInstance((ArrivalWindowServiceApiClient) this.arrivalWindowServiceApiClientProvider.get());
    }
}
