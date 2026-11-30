package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.service.business.DestinationCode;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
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
