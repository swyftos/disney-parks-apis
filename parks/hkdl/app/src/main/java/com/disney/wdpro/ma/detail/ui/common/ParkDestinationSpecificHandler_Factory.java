package com.disney.wdpro.ma.detail.ui.common;

import com.disney.wdpro.commons.n;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class ParkDestinationSpecificHandler_Factory implements e<ParkDestinationSpecificHandler> {
    private final j<n> parkAppConfigurationProvider;

    private ParkDestinationSpecificHandler_Factory(j<n> jVar) {
        this.parkAppConfigurationProvider = jVar;
    }

    public static ParkDestinationSpecificHandler_Factory create(j<n> jVar) {
        return new ParkDestinationSpecificHandler_Factory(jVar);
    }

    public static ParkDestinationSpecificHandler newInstance(n nVar) {
        return new ParkDestinationSpecificHandler(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkDestinationSpecificHandler m50get() {
        return newInstance((n) this.parkAppConfigurationProvider.get());
    }
}
