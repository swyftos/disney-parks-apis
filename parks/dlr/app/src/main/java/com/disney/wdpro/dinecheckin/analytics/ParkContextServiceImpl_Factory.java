package com.disney.wdpro.dinecheckin.analytics;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ParkContextServiceImpl_Factory implements tk0.e<ParkContextServiceImpl> {
    private final tk0.j<DestinationCode> destinationCodeProvider;

    private ParkContextServiceImpl_Factory(tk0.j<DestinationCode> jVar) {
        this.destinationCodeProvider = jVar;
    }

    public static ParkContextServiceImpl_Factory create(tk0.j<DestinationCode> jVar) {
        return new ParkContextServiceImpl_Factory(jVar);
    }

    public static ParkContextServiceImpl newInstance(DestinationCode destinationCode) {
        return new ParkContextServiceImpl(destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkContextServiceImpl m3get() {
        return newInstance((DestinationCode) this.destinationCodeProvider.get());
    }
}
