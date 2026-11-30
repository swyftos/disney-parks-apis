package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ParkContextServiceImpl_Factory implements e<ParkContextServiceImpl> {
    private final j<DestinationCode> destinationCodeProvider;

    private ParkContextServiceImpl_Factory(j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static ParkContextServiceImpl_Factory create(j<DestinationCode> jVar) {
        return new ParkContextServiceImpl_Factory(jVar);
    }

    public static ParkContextServiceImpl newInstance(DestinationCode destinationCode) {
        return new ParkContextServiceImpl(destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkContextServiceImpl m990get() {
        return newInstance((DestinationCode) this.destinationCodeProvider.get());
    }
}
