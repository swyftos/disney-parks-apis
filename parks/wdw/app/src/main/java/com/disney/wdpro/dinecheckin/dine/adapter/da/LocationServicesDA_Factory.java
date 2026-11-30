package com.disney.wdpro.dinecheckin.dine.adapter.da;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class LocationServicesDA_Factory implements e<LocationServicesDA> {
    private final j<LocationServicesDA.ActionListener> actionListenerProvider;

    private LocationServicesDA_Factory(j<LocationServicesDA.ActionListener> jVar) {
        this.actionListenerProvider = jVar;
    }

    public static LocationServicesDA_Factory create(j<LocationServicesDA.ActionListener> jVar) {
        return new LocationServicesDA_Factory(jVar);
    }

    public static LocationServicesDA newInstance(LocationServicesDA.ActionListener actionListener) {
        return new LocationServicesDA(actionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesDA m125get() {
        return newInstance((LocationServicesDA.ActionListener) this.actionListenerProvider.get());
    }
}
